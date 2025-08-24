package com.chat.chat.repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.chat.chat.model.ChatRoom;

public interface ChatRoomRepository extends JpaRepository<ChatRoom, Long> {

    Optional<ChatRoom> findByChatId(String chatId);


}
