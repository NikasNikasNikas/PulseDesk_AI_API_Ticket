package com.pulsedesk.pulsedesk.controllers;

import com.pulsedesk.pulsedesk.dtos.TicketResponseDTO;
import com.pulsedesk.pulsedesk.services.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class TicketController {
    private final TicketService ticketService;

    @GetMapping("/tickets")
    public List<TicketResponseDTO> getAllTickets() {
        return ticketService.getAllTickets();
    }

    @GetMapping("/tickets/{ticketId}")
    public TicketResponseDTO getTicketById(@PathVariable Long ticketId) {
        return ticketService.getTicketById(ticketId);
    }
}
