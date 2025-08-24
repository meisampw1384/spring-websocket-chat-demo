package com.chat.chat.service;

import com.chat.chat.model.ChatRoom;
import com.chat.chat.repository.ChatRoomRepository;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ChatRoomService {

    private final ChatRoomRepository chatRoomRepository;

    public String getChatRoomId(Long senderId, Long recipientId) {

        String chatId = generateChatId(senderId, recipientId);

        return chatRoomRepository.findByChatId(chatId)
                .map(ChatRoom::getChatId)
                .orElseGet(() -> {
                    ChatRoom newChatRoom = ChatRoom.builder()
                            .chatId(chatId)
                            .senderId(senderId)
                            .recipientId(recipientId)
                            .build();
                    chatRoomRepository.save(newChatRoom);
                    return chatId;
                });
    }

    public Optional<String> getChatRoomIdReadOnly(Long senderId, Long recipientId) {
        String chatId = generateChatId(senderId, recipientId);
        return chatRoomRepository.findByChatId(chatId)
                .map(ChatRoom::getChatId);
    }

    private String generateChatId(Long senderId, Long recipientId) {

        if (senderId > recipientId) {
            Long temp = senderId;
            senderId = recipientId;
            recipientId = temp;
        }
        return String.format("%d_%d", senderId, recipientId);
    }
}