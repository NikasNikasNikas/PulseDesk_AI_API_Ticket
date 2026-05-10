package com.pulsedesk.pulsedesk.models.entities;

import com.pulsedesk.pulsedesk.models.enums.Category;
import com.pulsedesk.pulsedesk.models.enums.Priority;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.TABLE)
    private Long id;
    private String title;

    //@Enumerated(EnumType.STRING)
    private Category category;

   // @Enumerated(EnumType.STRING)
    private Priority priority;

    private String summary;
    private Long sourceCommentId;
    private LocalDateTime createdAt;
}