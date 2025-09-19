package com.ifride.core.chat.service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import com.ifride.core.auth.model.entity.User;
import com.ifride.core.chat.model.ChatMessage;
import com.ifride.core.chat.model.ChatRoom;
import com.ifride.core.chat.repository.ChatMessageRepository;
import com.ifride.core.chat.repository.ChatRoomRepository;

import org.springframework.transaction.annotation.Transactional;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final ChatMessageRepository messageRepository;
    private final ChatRoomRepository roomRepository;
    private final SimpMessagingTemplate messagingTemplate;


    public List<ChatRoom> getMyChatRooms(String userId) {
        return roomRepository.findByUserIdsContaining(userId);
    }

    public List<ChatMessage> getMessagesForChatRoom(String chatRoomId, User currentUser) {
        return messageRepository.findByChatRoomId(chatRoomId);
    }

    @Transactional
    public void processAndSendMessage(ChatMessage chatMessage) {
        chatMessage.setTimestamp(Instant.now());
        messageRepository.save(chatMessage);

        Optional<ChatRoom> roomOpt = roomRepository.findById(chatMessage.getChatRoomId());
        if (roomOpt.isPresent()) {
            ChatRoom room = roomOpt.get();
            room.setLastMessageContent(chatMessage.getContent());
            room.setLastMessageSenderId(chatMessage.getSenderId());
            room.setLastMessageTimestamp(chatMessage.getTimestamp());
            roomRepository.save(room);

            room.getUsersId().forEach(participantId -> {
                messagingTemplate.convertAndSend("/topic/messages/" + participantId, chatMessage);
            });
        }
    }
}