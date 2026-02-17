package com.example.chatApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.chatApp.dto.SendMessageRequest;
import com.example.chatApp.model.ChatUser;
import com.example.chatApp.model.Message;
import com.example.chatApp.repository.ChatUserRepository;
import com.example.chatApp.service.MessageService;

@RestController
@CrossOrigin("*")
public class MessageController {

    @Autowired
    private MessageService service;

    @PostMapping("/message/send")
    public Message send(@RequestBody SendMessageRequest body) {
        return service.sendMessage(body.getSender(), body.getMessage());
    }

    @GetMapping("/messages")
    public List<Message> all() {
        return service.getMessages();
    }

    @DeleteMapping("/message/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteMessage(id);
    }
}
