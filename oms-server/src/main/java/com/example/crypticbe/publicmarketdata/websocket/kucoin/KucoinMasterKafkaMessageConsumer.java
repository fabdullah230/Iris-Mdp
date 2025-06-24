package com.example.crypticbe.publicmarketdata.websocket.kucoin;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.function.Consumer;

@Component
public class KucoinMasterKafkaMessageConsumer {

    private Consumer<JsonNode> messageConsumer;
    private ObjectMapper objectMapper = new ObjectMapper();

    private final KucoinFrontendWebSocketClientHandler kucoinFrontendWebSocketClientHandler;

    @Autowired
    public KucoinMasterKafkaMessageConsumer(KucoinFrontendWebSocketClientHandler kucoinFrontendWebSocketClientHandler){
        this.kucoinFrontendWebSocketClientHandler = kucoinFrontendWebSocketClientHandler;
    }

    @KafkaListener(topics = "kucoin-master", groupId = "kucoin-group-new")
    public void listen(String message) throws IOException {
        JsonNode jsonMessage = objectMapper.readTree(message);
//        System.out.println("Kucoin: Consumer: " + jsonMessage);
        kucoinFrontendWebSocketClientHandler.handleKafkaMessage(jsonMessage);

        if (messageConsumer != null) {
            messageConsumer.accept(jsonMessage);
        }

    }

    public void setMessageConsumer(Consumer<JsonNode> messageConsumer) {
        this.messageConsumer = messageConsumer;
    }
}