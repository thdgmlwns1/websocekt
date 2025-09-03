package com.example.demo.controller;

import com.example.demo.dto.TravelPlanMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class TravelPlanController {

    @MessageMapping("/plan")              // 클라이언트가 "/app/plan" 으로 보낸 메시지 처리
    @SendTo("/subscribe/plans")               // 모든 구독자에게 브로드캐스트
    public TravelPlanMessage broadcast(TravelPlanMessage message) {
        return message;
    }
}
