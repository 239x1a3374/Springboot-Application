package com.gprec.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.gprec.demo.dto.SendMessageRequest;
import com.gprec.demo.model.Message;


@RestController
public class MessageController {
    @Autowired
    private com.gprec.demo.service.MessageService service;

    @PostMapping("/message/send")
    public Message sendMessage(@RequestBody SendMessageRequest body){
        return service.sendMessage(body.getSender(), body.getContent());
    }

    @GetMapping("/messages")
    public List<Message> getMessages(){
        return service.getMessages();
    }
}
