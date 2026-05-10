package com.pulsedesk.pulsedesk.services;

import com.pulsedesk.pulsedesk.models.TicketDecision;
import com.pulsedesk.pulsedesk.models.entities.Comment;
import com.pulsedesk.pulsedesk.models.entities.Ticket;
import com.pulsedesk.pulsedesk.repositories.CommentRepository;
import com.pulsedesk.pulsedesk.repositories.TicketRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import tools.jackson.databind.ObjectMapper;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class HuggingFaceService {
    @Value("${huggingface.api.url}")
    private String apiUrl;
    @Value("${huggingface.api.token}")
    private String apiToken;

    private final RestTemplate restTemplate = new RestTemplate();

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private TicketRepository ticketRepository;

    @Transactional
    public void handleComment(Comment comment) {
        String aiResponse = analyzeComment(comment.getText());
        TicketDecision decision = parseAiResponse(aiResponse);

        if (decision.isShouldCreateTicket()) {
            Ticket ticket = new Ticket();
            ticket.setTitle(decision.getTitle());
            ticket.setCategory(decision.getCategory());
            ticket.setPriority(decision.getPriority());
            ticket.setSummary(decision.getSummary());
            ticket.setSourceCommentId(comment.getId());
            ticket.setCreatedAt(LocalDateTime.now());

            ticketRepository.save(ticket);
        }
        comment.setProcessed(true);
        commentRepository.save(comment);
    }

    public String analyzeComment(String comment) {
        try {
            String prompt = buildPrompt(comment);

            HttpHeaders headers = new HttpHeaders();
            headers.setBearerAuth(apiToken);
            headers.setContentType(MediaType.APPLICATION_JSON);

            Map<String, Object> body = Map.of(
                    "model", "Qwen/Qwen2.5-7B-Instruct",
                    "messages", List.of(
                            Map.of(
                                    "role", "user",
                                    "content", prompt
                            )
                    ),
                    "max_tokens", 200,
                    "temperature", 0.2
            );

            HttpEntity<Map<String, Object>> entity =
                    new HttpEntity<>(body, headers);

            ResponseEntity<String> response =
                    restTemplate.postForEntity(
                            apiUrl,
                            entity,
                            String.class
                    );

            return response.getBody();

        } catch (Exception e) {
            return "{\"shouldCreateTicket\":false}";
        }
    }

    private String buildPrompt(String comment) {
        return "You are a support ticket triage system. For the comment below, output ONLY valid JSON.\n" +
                "If it describes an issue or request that requires action, output:\n" +
                "{ \"shouldCreateTicket\": true, \"title\": \"short title\", \"category\": \"bug|feature|billing|account|other\", \"priority\": \"low|medium|high\", \"summary\": \"short summary\" }\n" +
                "Category guidelines:\n" +
                "- bug: technical issues, errors, crashes, broken functionality, unexpected behavior\n" +
                "- feature: new functionality requests, improvements, enhancements to a website looks or behaviour, additions to existing features\n" +
                "- billing: payment problems, subscription issues, invoice errors, refund requests, pricing concerns\n" +
                "- account: login issues, profile problems, password resets, registration difficulties, access problems\n" +
                "- other: everything else that requires action but doesn't fit above (usability feedback, content issues, performance concerns, documentation problems)\n\n" +
                "If it is just a compliment or irrelevant engagement, output: { \"shouldCreateTicket\": false }\n\n" +
                "Comment: \"" + comment + "\"";
    }

    public TicketDecision parseAiResponse(String aiOutput) {
        try {
            ObjectMapper mapper = new ObjectMapper();

            Map<String, Object> root = mapper.readValue(aiOutput, Map.class);

            List<Map<String, Object>> choices = (List<Map<String, Object>>) root.get("choices");

            if (choices == null || choices.isEmpty()) {
                return fallbackDecision();
            }

            Map<String, Object> message =
                    (Map<String, Object>) choices.get(0).get("message");

            if (message == null) {
                return fallbackDecision();
            }

            String content = (String) message.get("content");

            if (content == null || content.isBlank()) {
                return fallbackDecision();
            }

            int start = content.indexOf('{');
            int end = content.lastIndexOf('}');

            if (start == -1 || end == -1 || start >= end) {
                return fallbackDecision();
            }

            String jsonCandidate =
                    content.substring(start, end + 1);

            return mapper.readValue(
                    jsonCandidate,
                    TicketDecision.class
            );

        } catch (Exception e) {
            return fallbackDecision();
        }
    }

    private TicketDecision fallbackDecision() {
        TicketDecision decision = new TicketDecision();
        decision.setShouldCreateTicket(false);
        return decision;
    }

}
