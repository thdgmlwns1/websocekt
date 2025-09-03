package com.example.demo.cofig;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker // STOMP 사용
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        // /topic 으로 시작하는 메시지를 브로커가 구독자에게 전달
        //해당 파라미터의 접두사가 붙은 목적지(구독자)에 메시지를 보낼
        config.enableSimpleBroker("/subscribe");
        // 클라이언트가 메시지 보낼 때 /app 으로 시작
        config.setApplicationDestinationPrefixes("/app");
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // ws://localhost:8080/ws 연결 엔드포인트
        registry.addEndpoint("/ws")
                //CORS (Cross-Origin Resource Sharing) 문제를 해결하기 위한 설정
                .setAllowedOriginPatterns("*")
                //SockJS 라이브러리를 활성화하는 설정 구 브라우저 라면 필요
                .withSockJS();
    }
}
