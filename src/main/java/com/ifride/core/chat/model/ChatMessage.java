package com.ifride.core.chat.model;

import java.time.Instant;

import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.persistence.Id;
import lombok.Data;

@Data
@Document(collection="chat=messages")
public class ChatMessage {
    
    @Id
    private String id;
    private String chatRoomId;
    private String senderId;
    private String text;
    private Instant timestamp;
}
