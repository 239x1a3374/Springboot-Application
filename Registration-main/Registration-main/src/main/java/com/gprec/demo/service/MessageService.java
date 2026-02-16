package com.gprec.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gprec.demo.model.Message;
import com.gprec.demo.repository.MessageRepository;

@Service
public class MessageService {
    @Autowired
    private MessageRepository repository;

    public Message sendMessage(String sender, String content){
        Message message = new Message(sender, content);
        Message savedMessage = repository.save(message);
        return savedMessage;
    }

    public List<Message> getMessages(){
        return repository.findAll();
    }
}
