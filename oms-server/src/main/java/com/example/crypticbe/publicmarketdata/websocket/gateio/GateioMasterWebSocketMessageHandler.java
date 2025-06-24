package com.example.crypticbe.publicmarketdata.websocket.gateio;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;
import java.time.Instant;

public class GateioMasterWebSocketMessageHandler extends TextWebSocketHandler {

    private static GateioMasterWebSocketMessageHandler instance = null;

    private final GateioMasterKafkaMessageProducer kafkaMessageProducer;
    private WebSocketSession session;

    public boolean websocketSessionAlive;

    private GateioMasterWebSocketMessageHandler(GateioMasterKafkaMessageProducer kafkaMessageProducer) {
        this.kafkaMessageProducer = kafkaMessageProducer;
    }

    public static synchronized GateioMasterWebSocketMessageHandler getInstance() {
        if (instance == null) {
            instance = new GateioMasterWebSocketMessageHandler(new GateioMasterKafkaMessageProducer());
        }
        return instance;
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        this.session = session;
        this.websocketSessionAlive = true;
        try {
            subscribe("BTC_USDT");
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
    @Override
    public void handleTextMessage(WebSocketSession session, TextMessage message) {
//        System.out.println("Gateio: Producer: "+ message.getPayload());
        kafkaMessageProducer.send("gateio-master", message.getPayload()); // replace with your Kafka topic
    }
    public void send(String message) {
        try {
            session.sendMessage(new TextMessage(message));
        } catch (Exception e) {
            websocketSessionAlive = false;
            throw new RuntimeException(e);
        }
    }

    public void subscribe(String symbol) throws IOException {

        String spotTickerRequest = "{\"time\": "+ Instant.now().getEpochSecond() +",\"channel\": \"spot.tickers\",\"event\": \""+ "subscribe" +"\",\"payload\": [\""+symbol+"\"]}";

        String spotOrderbookRequest =
                "{" +
                        "\"time\": "+ Instant.now().getEpochSecond()+ "," +
                        "\"channel\": \"spot.order_book\"," +
                        "\"event\": \""+ "subscribe" +"\"," +
                        "\"payload\": [\""+ symbol +"\", \""+"20"+"\", \""+ "100ms" +"\"]" +
                        "}";

        String spotTradesRequest = "{\"time\": "+ Instant.now().getEpochSecond() +",\"channel\": \"spot.trades\",\"event\": \""+ "subscribe" +"\",\"payload\": [\""+symbol+"\"]}";


        send(spotTickerRequest);


        send(spotOrderbookRequest);


        send(spotTradesRequest);
    }

    public void unsubscribe(String symbol) throws IOException {

        String spotTickerRequest = "{\"time\": "+ Instant.now().getEpochSecond() +",\"channel\": \"spot.tickers\",\"event\": \""+ "unsubscribe" +"\",\"payload\": [\""+symbol+"\"]}";

        String spotOrderbookRequest =
                "{" +
                        "\"time\": "+ Instant.now().getEpochSecond()+ "," +
                        "\"channel\": \"spot.order_book\"," +
                        "\"event\": \""+ "unsubscribe" +"\"," +
                        "\"payload\": [\""+ symbol +"\", \""+"5"+"\", \""+ "100ms" +"\"]" +
                        "}";

        String spotTradesRequest = "{\"time\": "+ Instant.now().getEpochSecond() +",\"channel\": \"spot.trades\",\"event\": \""+ "unsubscribe" +"\",\"payload\": [\""+symbol+"\"]}";


        send(spotTickerRequest);


        send(spotOrderbookRequest);


        send(spotTradesRequest);
    }

    @Scheduled(fixedRate = 10000) // Ping every 10 seconds
    public void schedulePing() {

        String ping = "{\"time\": "+ Instant.now().getEpochSecond() +",\"channel\": \"spot.ping\"}";

        send(ping);
    }


}
