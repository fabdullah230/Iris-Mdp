package com.example.crypticbe.publicmarketdata.websocket.binance;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

public class BinanceMasterWebSocketMessageHandler extends TextWebSocketHandler {

    private static BinanceMasterWebSocketMessageHandler instance = null;
    private static final AtomicInteger uniqueId = new AtomicInteger(1);

    private final BinanceMasterKafkaMessageProducer binanceMasterKafkaMessageProducer;
    private WebSocketSession session;

    public boolean websocketSessionAlive;
    private final ObjectMapper objectMapper = new ObjectMapper();

    private BinanceMasterWebSocketMessageHandler(BinanceMasterKafkaMessageProducer binanceMasterKafkaMessageProducer) {
        this.binanceMasterKafkaMessageProducer = binanceMasterKafkaMessageProducer;
    }

    public static synchronized BinanceMasterWebSocketMessageHandler getInstance() {
        if (instance == null) {
            instance = new BinanceMasterWebSocketMessageHandler(new BinanceMasterKafkaMessageProducer());
        }
        return instance;
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus c){
        System.out.println("Session " + session + " closed, reason: " + c.getReason());
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        this.session = session;
        this.websocketSessionAlive = true;
        try {
            subscribe("bnbbtc");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void handleTextMessage(WebSocketSession session, TextMessage message) {
//        System.out.println("Binance: Producer: "+ message.getPayload());


        /**
         * this needs to be simplified, no need to pass to kafka
         * pass directly to FE clients

         * pass into kafka producer should be optional, it should serve as downstream data for
         * trading algorithms
         */



        binanceMasterKafkaMessageProducer.send("binance-master", message.getPayload()); // replace with your Kafka topic
    }


    public void send(String message) {
        try {
            System.out.println(message);
            session.sendMessage(new TextMessage(message));
        } catch (Exception e) {
            websocketSessionAlive = false;
            throw new RuntimeException(e);
        }
    }


    public void subscribe(String symbol) throws IOException {
        String[] streams = {"@trade", "@ticker", "@depth"};
        String[] params = new String[streams.length];

        for (int i = 0; i < streams.length; i++) {
            params[i] = symbol.toLowerCase() + streams[i];
        }

        String request = String.format("{\"method\": \"SUBSCRIBE\", \"params\": %s, \"id\": %d}", objectMapper.writeValueAsString(params), uniqueId.getAndIncrement());
        send(request);
    }

    public void unsubscribe(String symbol) throws IOException {
        String[] streams = {"@trade", "@ticker", "@depth"};
        String[] params = new String[streams.length];

        for (int i = 0; i < streams.length; i++) {
            params[i] = symbol.toLowerCase() + streams[i];
        }

        String request = String.format("{\"method\": \"UNSUBSCRIBE\", \"params\": %s, \"id\": %d}", objectMapper.writeValueAsString(params), uniqueId.getAndIncrement());
        send(request);
    }
}