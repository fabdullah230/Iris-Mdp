package com.example.crypticbe.publicmarketdata.websocket.kucoin;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.websocket.ContainerProvider;
import org.apache.tomcat.websocket.WsWebSocketContainer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.socket.client.WebSocketConnectionManager;
import org.springframework.web.socket.client.standard.StandardWebSocketClient;

import jakarta.annotation.PostConstruct;

@Component
public class KucoinMasterWebSocketConnection {

    private final KucoinMasterKafkaMessageProducer kafkaMessageProducer;
    private final KucoinMasterWebSocketMessageHandler messageHandler;

    @Autowired
    public KucoinMasterWebSocketConnection(KucoinMasterKafkaMessageProducer kafkaMessageProducer, KucoinMasterWebSocketMessageHandler kucoinMasterWebSocketMessageHandler) {
        this.kafkaMessageProducer = kafkaMessageProducer;
        this.messageHandler = kucoinMasterWebSocketMessageHandler;
    }

    @Scheduled(fixedRate = 10000)
    private void keepMasterWebsocketConnectionAlive(){
        if (!messageHandler.websocketSessionAlive){
            connect();
        }
    }

    @PostConstruct
    public void connect() {

        WsWebSocketContainer container = (WsWebSocketContainer) ContainerProvider.getWebSocketContainer();
        // Set the max text message buffer size (the size in bytes)
        container.setDefaultMaxTextMessageBufferSize(1024 * 1024);

        StandardWebSocketClient standardClient = new StandardWebSocketClient(container);


        try {
            RestTemplate restTemplate = new RestTemplate();
            String response = restTemplate.postForObject("https://api.kucoin.com/api/v1/bullet-public", null, String.class);

            ObjectMapper mapper = new ObjectMapper();
            JsonNode rootNode = mapper.readTree(response);

            String token = rootNode.path("data").path("token").asText();
            String endpoint = rootNode.path("data").path("instanceServers").get(0).path("endpoint").asText();

            String id = String.valueOf(System.currentTimeMillis());
            WebSocketConnectionManager manager = new WebSocketConnectionManager(
                    standardClient,
                    messageHandler,
                    endpoint + "?token=" + token + "&connectId=" + id);
            manager.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}