package com.pulsedesk.pulsedesk.services;


import com.pulsedesk.pulsedesk.dtos.TicketResponseDTO;
import com.pulsedesk.pulsedesk.models.entities.Ticket;
import com.pulsedesk.pulsedesk.repositories.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;

    @Transactional(readOnly = true)
    public List<TicketResponseDTO> getAllTickets() {
        return ticketRepository.findAll()
                .stream()
                .map(this::ticketToResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public TicketResponseDTO getTicketById(Long id) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found with id: " + id));
        return ticketToResponseDTO(ticket);
    }

    private TicketResponseDTO ticketToResponseDTO(Ticket ticket) {
        TicketResponseDTO response = new TicketResponseDTO();
        response.setId(ticket.getId());
        response.setTitle(ticket.getTitle());
        response.setCategory(ticket.getCategory());
        response.setPriority(ticket.getPriority());
        response.setSummary(ticket.getSummary());
        response.setSourceCommentId(ticket.getSourceCommentId());
        response.setCreatedAt(ticket.getCreatedAt());
        return response;
    }
}