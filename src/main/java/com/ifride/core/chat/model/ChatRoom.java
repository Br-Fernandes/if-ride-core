package com.ifride.core.chat.model;

import java.time.Instant;
import java.util.List;

import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.persistence.Id;
import lombok.Data;

@Data
@Document(collection="chat_rooms")
public class ChatRoom {
    
    @Id
    private String id;

    private List<String> usersId;
    private String lastMessage;
    private String lastMessageSenderId;
    private Instant lastMessageTimestamp;
}
