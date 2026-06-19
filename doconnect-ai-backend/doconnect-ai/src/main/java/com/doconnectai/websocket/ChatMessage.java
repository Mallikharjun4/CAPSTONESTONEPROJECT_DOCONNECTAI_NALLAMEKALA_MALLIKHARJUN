package com.doconnectai.websocket;

import lombok.Data;

@Data
public class ChatMessage {

    private String sender;
    private String content;
}