package com.pulsedesk.pulsedesk.models;

import com.pulsedesk.pulsedesk.models.enums.Category;
import com.pulsedesk.pulsedesk.models.enums.Priority;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TicketDecision {
    private boolean shouldCreateTicket;
    private String title;
    private Category category;
    private Priority priority;
    private String summary;
}