package ru.itis.khairullovruslan.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ChatMessage {
    private Long senderId;
    private String senderUsername;
    private String role;
    private String content;
    private LocalDateTime time;
    private Long clientId;
}