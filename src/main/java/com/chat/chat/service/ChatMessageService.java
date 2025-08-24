package com.chat.chat.service;

import com.chat.chat.model.ChatMessage;
import com.chat.chat.repository.ChatMessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ChatMessageService {

    private final ChatMessageRepository chatMessageRepository;
    private final ChatRoomService chatRoomService;

    public ChatMessage save(ChatMessage chatMessage) {
        String chatId = chatRoomService.getChatRoomId(
                chatMessage.getSenderId(),
                chatMessage.getRecipientId());

        chatMessage.setChatId(chatId);
        chatMessage.setTimestamp(new Date());

        return chatMessageRepository.save(chatMessage);
    }

    public List<ChatMessage> findChatMessages(Long senderId, Long recipientId) {
        Optional<String> chatIdOpt = chatRoomService.getChatRoomIdReadOnly(senderId, recipientId);
        if (chatIdOpt.isPresent()) {
            return chatMessageRepository.findByChatIdOrderByTimestamp(chatIdOpt.get());
        }
        return Collections.emptyList();
    }
}
