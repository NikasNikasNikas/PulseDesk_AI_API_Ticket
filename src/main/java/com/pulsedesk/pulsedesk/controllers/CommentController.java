package com.pulsedesk.pulsedesk.controllers;

import com.pulsedesk.pulsedesk.dtos.CommentRequestDTO;
import com.pulsedesk.pulsedesk.dtos.CommentResponseDTO;
import com.pulsedesk.pulsedesk.services.CommentService;
import com.pulsedesk.pulsedesk.services.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor

public class CommentController {
    private final CommentService commentService;

    @PostMapping("/comments")
    public CommentResponseDTO submitComment(@RequestBody CommentRequestDTO request) {
        return  commentService.postComment(request);
    }

    @GetMapping("/comments")
    public List<CommentResponseDTO> getAllComments() {
        return commentService.getAllComments();
    }

}
