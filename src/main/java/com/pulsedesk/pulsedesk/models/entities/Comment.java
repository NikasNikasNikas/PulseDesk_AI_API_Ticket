package com.pulsedesk.pulsedesk.models.entities;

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
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.TABLE)
    private Long id;
    private String text;
    private String channel;
    private LocalDateTime createdAt;
    private boolean processed;
}