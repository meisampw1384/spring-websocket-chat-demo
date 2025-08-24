package com.chat.chat.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.chat.chat.model.ChatMessage;

public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {

    @Query("SELECT m FROM ChatMessage m WHERE m.chatId = :chatId ORDER BY m.timestamp ASC")
    List<ChatMessage> findByChatIdOrderByTimestamp(String chatId);

}
