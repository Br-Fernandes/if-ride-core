package com.ifride.core.chat.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.ifride.core.chat.model.ChatRoom;

public interface ChatRoomRepository extends MongoRepository<ChatRoom, String> {

    List<ChatRoom> findByUserIdsContaining(String userId);
}
