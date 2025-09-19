package com.ifride.core.chat.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.ifride.core.chat.model.ChatMessage;

public interface ChatMessageRepository extends MongoRepository<ChatMessage, String>{
    
    List<ChatMessage> findByChatRoomId(String chatRoomId);
}
