package com.chat.chat.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.chat.chat.model.Status;
import com.chat.chat.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    
    Optional<User> findByUsername(String username);
    Optional<User> findById(Long id);
 
    List<User> findByStatus(Status status);
   
    
}
