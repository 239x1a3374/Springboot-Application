package com.example.chatApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.chatApp.model.ChatUser;

public interface ChatUserRepository 
        extends JpaRepository<ChatUser, Long> {

    ChatUser findByUsername(String username);
}
