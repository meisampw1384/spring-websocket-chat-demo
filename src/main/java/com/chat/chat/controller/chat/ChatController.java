package com.chat.chat.controller.chat;

import com.chat.chat.model.ChatMessage;
import com.chat.chat.model.SecurityUser;
import com.chat.chat.service.ChatMessageService;
import com.chat.chat.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.security.Principal;
import java.util.List;

@Controller
@RequiredArgsConstructor
@Slf4j
public class ChatController {

    private final ChatMessageService chatMessageService;
    private final SimpMessagingTemplate messagingTemplate;
    private final UserService userService;

    @MessageMapping("/chat")
    public void processMessage(@Payload ChatMessage chatMessage, Principal principal) {
        ChatMessage savedMsg = chatMessageService.save(chatMessage);
        String recipientUsername = userService.findUsernameById(savedMsg.getRecipientId());

        String destination = "/queue/messages-" + recipientUsername;
        log.info("Sending message to explicit queue destination: {}", destination);

        messagingTemplate.convertAndSend(destination, savedMsg);
    }

    @GetMapping("/messages/{recipientId}")
    public ResponseEntity<List<ChatMessage>> findChatMessages(
            @PathVariable Long recipientId,
            Authentication authentication) {
        SecurityUser userDetails = (SecurityUser) authentication.getPrincipal();
        Long senderId = userDetails.getUser().getId();

       
        List<ChatMessage> messages = chatMessageService.findChatMessages(senderId, recipientId);

        return ResponseEntity.ok(messages);
    }
}