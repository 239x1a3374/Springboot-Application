package com.example.chatApp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.chatApp.model.Message;
import com.example.chatApp.repository.MessageRepository;

@Service
public class MessageService {

    @Autowired
    private MessageRepository repository;

    public Message sendMessage(String sender, String content){
        Message message = new Message(sender, content);
        return repository.save(message);
    }

    public List<Message> getMessages(){
        return repository.findAll();
    }

    public void deleteMessage(Long id){
        repository.deleteById(id);
    }
}
