package com.example.crypticbe.publicmarketdata.websocket.kucoin;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;

@Component
public class KucoinMasterWebSocketMessageHandler extends TextWebSocketHandler {

    private final KucoinMasterKafkaMessageProducer kafkaMessageProducer;
    private WebSocketSession session;

    public boolean websocketSessionAlive;

    public KucoinMasterWebSocketMessageHandler(KucoinMasterKafkaMessageProducer kafkaMessageProducer) {
        this.kafkaMessageProducer = kafkaMessageProducer;
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        this.session = session;
        this.websocketSessionAlive = true;
        try {
            subscribe("BTC-USDT");
        } catch (IOException e) {
            System.out.println("Problem started here");
            e.printStackTrace();
        }
    }

    @Override
    public void handleTextMessage(WebSocketSession session, TextMessage message) {
        //System.out.println("Kucoin: Producer: "+ message.getPayload());
        kafkaMessageProducer.send("kucoin-master", message.getPayload());
    }

    public void send(String message)  {
        try {
            session.sendMessage(new TextMessage(message));
        } catch (Exception e) {
            websocketSessionAlive = false;
            throw new RuntimeException(e);
        }
    }

    public void subscribe(String symbol) throws IOException {
        String tickerTopic = String.format("/market/snapshot:%s", symbol);
        String level2Depth50Topic = String.format("/spotMarket/level2Depth50:%s", symbol);
        String matchTopic = String.format("/market/match:%s", symbol);

        sendSubscriptionRequest(matchTopic);
        sendSubscriptionRequest(tickerTopic);
        sendSubscriptionRequest(level2Depth50Topic);

    }

    public void unsubscribe(String symbol) throws IOException {
        String tickerTopic = String.format("/market/snapshot:%s", symbol);
        String level2Depth50Topic = String.format("/spotMarket/level2Depth50:%s", symbol);
        String matchTopic = String.format("/market/match:%s", symbol);

        sendUnsubscriptionRequest(matchTopic);
        sendUnsubscriptionRequest(tickerTopic);
        sendUnsubscriptionRequest(level2Depth50Topic);

    }

    private void sendSubscriptionRequest(String topic) throws IOException {
        String subscribeRequest = String.format(
                "{" +
                        "\"id\": %d," +
                        "\"type\": \"subscribe\"," +
                        "\"topic\": \"%s\"," +
                        "\"privateChannel\": false," +
                        "\"response\": true" +
                        "}", System.currentTimeMillis(), topic);
        send(subscribeRequest);
    }

    private void sendUnsubscriptionRequest(String topic) throws IOException {
        String unsubscribeRequest = String.format(
                "{" +
                        "\"id\": %d," +
                        "\"type\": \"unsubscribe\"," +
                        "\"topic\": \"%s\"," +
                        "\"privateChannel\": false," +
                        "\"response\": true" +
                        "}", System.currentTimeMillis(), topic);
        send(unsubscribeRequest);
    }

    @Scheduled(fixedRate = 10000) // Ping every 10 seconds
    public void schedulePing() {
        String pingMessage = String.format(
                "{" +
                        "\"id\":\"%d\"," +
                        "\"type\":\"ping\"" +
                        "}", System.currentTimeMillis());
        send(pingMessage);
//            System.out.println(pingMessage);
    }
}