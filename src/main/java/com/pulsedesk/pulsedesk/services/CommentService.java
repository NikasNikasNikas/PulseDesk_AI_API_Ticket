package com.pulsedesk.pulsedesk.services;

import com.pulsedesk.pulsedesk.dtos.CommentRequestDTO;
import com.pulsedesk.pulsedesk.dtos.CommentResponseDTO;
import com.pulsedesk.pulsedesk.models.entities.Comment;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.pulsedesk.pulsedesk.repositories.CommentRepository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class CommentService {
    private final CommentRepository commentRepository;
    private final HuggingFaceService huggingFaceService;


    @Transactional
    public CommentResponseDTO postComment(CommentRequestDTO request) {
        Comment saved = createComment(request);

        huggingFaceService.handleComment(saved);

        return commentToResponseDTO(saved);
    }

    public Comment createComment(CommentRequestDTO request) {
        Comment comment = new Comment();
        comment.setText(request.getText());
        comment.setChannel(request.getChannel() != null ? request.getChannel() : "web form");
        comment.setCreatedAt(LocalDateTime.now());
        comment.setProcessed(false);
        Comment saved = commentRepository.save(comment);

        return saved;
    }



    @Transactional
    public List<CommentResponseDTO> getAllComments() {
        return commentRepository.findAll()
                .stream()
                .map(this::commentToResponseDTO)
                .collect(Collectors.toList());
    }

    private CommentResponseDTO commentToResponseDTO(Comment comment) {
        CommentResponseDTO response = new CommentResponseDTO();
        response.setId(comment.getId());
        response.setText(comment.getText());
        response.setChannel(comment.getChannel());
        response.setCreatedAt(comment.getCreatedAt());
        response.setProcessed(comment.isProcessed());
        return response;
    }

}
