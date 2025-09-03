package com.example.demo.controller;

import com.example.demo.dto.NoteMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class NoteController {

    @MessageMapping("/note")
    @SendTo("/subscribe/notes")
    public NoteMessage broadcast(NoteMessage message) {
        System.out.println("서버에서 받은 메시지 >>> sender="
                + message.getSender() + ", content=" + message.getContent());
        return message;
    }
}

