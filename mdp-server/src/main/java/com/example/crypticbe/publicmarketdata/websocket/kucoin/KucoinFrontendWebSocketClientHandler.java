package com.example.crypticbe.publicmarketdata.websocket.kucoin;

import com.example.crypticbe.publicmarketdata.websocket.model.MarketTradesUpdate;
import com.example.crypticbe.publicmarketdata.websocket.model.OrderBookUpdate;
import com.example.crypticbe.publicmarketdata.websocket.model.TickerUpdate;
import com.example.crypticbe.publicmarketdata.websocket.model.WebsocketEvent;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class KucoinFrontendWebSocketClientHandler extends TextWebSocketHandler {

    private ConcurrentHashMap<String, KucoinFrontendWebSocketClientConnection> clients = new ConcurrentHashMap<>();
    public Set<String> allSubscribedSymbols = new HashSet<>();
    private ObjectMapper objectMapper = new ObjectMapper();

    private Gson gson = new Gson();

    private final KucoinMasterWebSocketMessageHandler kucoinMasterWebSocketMessageHandler;

    @Autowired
    public KucoinFrontendWebSocketClientHandler(KucoinMasterWebSocketMessageHandler kucoinMasterWebSocketMessageHandler) throws IOException {
        this.kucoinMasterWebSocketMessageHandler = kucoinMasterWebSocketMessageHandler;
        allSubscribedSymbols.add("BTC-USDT");
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        clients.put(session.getId(), new KucoinFrontendWebSocketClientConnection(session));
    }

    @Override
    public void handleTextMessage(WebSocketSession session, TextMessage message) throws InterruptedException, IOException {
        KucoinFrontendWebSocketClientConnection clientConnection = clients.get(session.getId());

        JsonNode jsonMessage = objectMapper.readTree(message.getPayload());
        String event = jsonMessage.get("event").asText();
        String symbol = jsonMessage.get("symbol").asText().toUpperCase().replace("_", "-");


        if ("subscribe".equalsIgnoreCase(event)) {
            clientConnection.subscribeSymbol(symbol, allSubscribedSymbols);

            kucoinMasterWebSocketMessageHandler.subscribe(symbol);

            session.sendMessage(new TextMessage(gson.toJson(new WebsocketEvent("Kucoin", symbol, "Subscribe"))));
        } else if ("unsubscribe".equalsIgnoreCase(event)) {
            clientConnection.unsubscribeSymbol(symbol, allSubscribedSymbols);

            if (!"BTC-USDT".equals(symbol) && !isSymbolSubscribedByAnyClient(symbol)) {

                kucoinMasterWebSocketMessageHandler.unsubscribe(symbol);

            }
            session.sendMessage(new TextMessage(gson.toJson(new WebsocketEvent("Kucoin", symbol, "Unsubscribe"))));
        }
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        clients.remove(session.getId());
    }

    public void handleKafkaMessage(JsonNode jsonMessage) {
        String symbol = "";
        String parsedMessage = "";

        try{
            symbol = jsonMessage.get("topic").asText().split(":")[1];

            if (jsonMessage.get("topic").asText().contains("snapshot")) {
                parsedMessage = gson.toJson(TickerUpdate.parseKucoinSymbolTicker(jsonMessage.toString()));
            } else if (jsonMessage.get("topic").asText().contains("level2Depth50")) {
                parsedMessage = gson.toJson(OrderBookUpdate.parseKucoinOrderBookUpdate(jsonMessage.toString()));
            } else if (jsonMessage.get("topic").asText().contains("match")) {
                parsedMessage = gson.toJson(MarketTradesUpdate.parseKucoinMarketTrade(jsonMessage.toString()));
            }
        } catch (Exception e){
            System.out.println("Problem in parsing kucoin message: " + jsonMessage + ", reason: "+ e.getMessage());
        }

        for (KucoinFrontendWebSocketClientConnection clientConnection : clients.values()) {
            if (clientConnection.getSession().isOpen() && clientConnection.getSubscriptionSymbols().contains(symbol)) {
                try {
                    clientConnection.getSession().sendMessage(new TextMessage(parsedMessage));
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private boolean isSymbolSubscribedByAnyClient(String symbol) {
        for (KucoinFrontendWebSocketClientConnection clientConnection : clients.values()) {
            if (clientConnection.getSubscriptionSymbols().contains(symbol)) {
                return true;
            }
        }
        return false;
    }
}