package com.example.chatApp.dto;


@Data

public class SendMessageRequest {
    private String sender;
    private String message;
    public String getSender() {
        return sender;
    }
    public String getMessage() {
        return message;
    }
}