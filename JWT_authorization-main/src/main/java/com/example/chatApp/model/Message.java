package com.example.chatApp.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sender;
    private String content;
    private LocalDateTime time;

    public Message(){}

    public Message(String sender, String content){
        this.sender = sender;
        this.content = content;
        this.time = LocalDateTime.now();
    }

    public Long getId(){ return id; }

    public String getSender(){ return sender; }

    public String getContent(){ return content; }

    public LocalDateTime getTime(){ return time; }

    public void setSender(String sender){ this.sender = sender; }

    public void setContent(String content){ this.content = content; }
}
