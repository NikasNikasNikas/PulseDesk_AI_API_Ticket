package com.pulsedesk.pulsedesk.dtos;

import lombok.Data;

@Data
public class CommentRequestDTO {
    private String text;
    private String channel;
}
