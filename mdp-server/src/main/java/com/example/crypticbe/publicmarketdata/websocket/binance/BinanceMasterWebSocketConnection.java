package com.example.crypticbe.publicmarketdata.websocket.binance;

import jakarta.websocket.ContainerProvider;
import org.apache.tomcat.websocket.WsWebSocketContainer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.client.WebSocketConnectionManager;
import org.springframework.web.socket.client.standard.StandardWebSocketClient;

import jakarta.annotation.PostConstruct;

@Component
public class BinanceMasterWebSocketConnection {

    private final BinanceMasterKafkaMessageProducer kafkaMessageProducer;
    private final BinanceMasterWebSocketMessageHandler messageHandler;

    @Autowired
    public BinanceMasterWebSocketConnection(BinanceMasterKafkaMessageProducer kafkaMessageProducer) {
        this.kafkaMessageProducer = kafkaMessageProducer;
        this.messageHandler = BinanceMasterWebSocketMessageHandler.getInstance();
    }

    @PostConstruct
    public void connect() {

        WsWebSocketContainer container = (WsWebSocketContainer) ContainerProvider.getWebSocketContainer();
        // Set the max text message buffer size (the size in bytes)
        container.setDefaultMaxTextMessageBufferSize(1024 * 1024);

        StandardWebSocketClient standardClient = new StandardWebSocketClient(container);

        WebSocketConnectionManager manager = new WebSocketConnectionManager(
                standardClient,
                messageHandler,
                "wss://stream.binance.com:9443/stream");
        manager.start();
    }

    @Scheduled(fixedRate = 10000)
    private void keepMasterWebsocketConnectionAlive(){
        if (!messageHandler.websocketSessionAlive){
            connect();
        }
    }


}