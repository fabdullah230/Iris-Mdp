package com.example.crypticbe.publicmarketdata.websocket.binance;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.function.Consumer;

@Component
public class BinanceMasterKafkaMessageConsumer {

    private Consumer<JsonNode> messageConsumer;
    private ObjectMapper objectMapper = new ObjectMapper();

    @KafkaListener(topics = "binance-master", groupId = "binance-group-new")
    public void listen(String message) throws IOException {
        JsonNode jsonMessage = objectMapper.readTree(message);
//        System.out.println("Binance: Consumer: " + jsonMessage);
        BinanceFrontendWebSocketClientHandler handler = BinanceFrontendWebSocketClientHandler.getInstance();
        handler.handleKafkaMessage(jsonMessage);

        if (messageConsumer != null) {
            messageConsumer.accept(jsonMessage);
        }

    }

    public void setMessageConsumer(Consumer<JsonNode> messageConsumer) {
        this.messageConsumer = messageConsumer;
    }
}