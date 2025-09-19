package com.ifride.core.chat.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.Mapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.ifride.core.auth.model.entity.User;
import com.ifride.core.chat.model.ChatMessage;
import com.ifride.core.chat.model.ChatRoom;
import com.ifride.core.chat.service.ChatService;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class ChatController {
    
    private final ChatService chatService;

    @GetMapping("/v1/chats")
    public ResponseEntity<List<ChatRoom>> getMyChats(@AuthenticationPrincipal User currentUser) {
        List<ChatRoom> myChats = chatService.getMyChatRooms(currentUser.getId());
        return ResponseEntity.ok(myChats);
    }

    @GetMapping("/v1/chats/{chatRoomId}/messages")
    public ResponseEntity<List<ChatMessage>> getMessagesForChatRoom(
            @PathVariable String chatRoomId,
            @AuthenticationPrincipal User currentUser) {
        List<ChatMessage> messages = chatService.getMessagesForChatRoom(chatRoomId, currentUser);
        return ResponseEntity.ok(messages);      
    }

    @MessageMapping("/chat.sendMessage")
    public void sendMessage(@Payload ChatMessage chatMessage) {
        chatService.processAndSendMessage(chatMessage);
    }
}
