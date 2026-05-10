package com.pulsedesk.pulsedesk.dtos;

import com.pulsedesk.pulsedesk.models.enums.Category;
import com.pulsedesk.pulsedesk.models.enums.Priority;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class TicketResponseDTO {
    private Long id;
    private String title;
    private Category category;
    private Priority priority;
    private String summary;
    private Long sourceCommentId;
    private LocalDateTime createdAt;
}
