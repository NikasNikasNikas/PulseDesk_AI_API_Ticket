package com.pulsedesk.pulsedesk.dtos;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class CommentResponseDTO {
    private Long id;
    private String text;
    private String channel;
    private LocalDateTime createdAt;
    private boolean processed;
}
