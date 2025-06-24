package com.example.crypticbe.publicmarketdata.websocket.gateio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.client.WebSocketConnectionManager;
import org.springframework.web.socket.client.standard.StandardWebSocketClient;

import jakarta.annotation.PostConstruct;

@Component
public class GateioMasterWebSocketConnection {

    private final GateioMasterKafkaMessageProducer kafkaMessageProducer;
    private final GateioMasterWebSocketMessageHandler messageHandler;

    @Autowired
    public GateioMasterWebSocketConnection(GateioMasterKafkaMessageProducer kafkaMessageProducer) {
        this.kafkaMessageProducer = kafkaMessageProducer;
        this.messageHandler = GateioMasterWebSocketMessageHandler.getInstance();
    }

    @Scheduled(fixedRate = 10000)
    private void keepMasterWebsocketConnectionAlive(){
        if (!messageHandler.websocketSessionAlive){
            connect();
        }
    }

    @PostConstruct
    public void connect() {
        WebSocketConnectionManager manager = new WebSocketConnectionManager(
                new StandardWebSocketClient(),
                GateioMasterWebSocketMessageHandler.getInstance(),
                "wss://api.gateio.ws/ws/v4/"); // replace with your WebSocket URL
        manager.start();
    }


}