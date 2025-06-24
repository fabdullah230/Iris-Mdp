package com.example.crypticbe.publicmarketdata.websocket.binance;


import com.example.crypticbe.publicmarketdata.websocket.model.MarketTradesUpdate;
import com.example.crypticbe.publicmarketdata.websocket.model.OrderBookUpdate;
import com.example.crypticbe.publicmarketdata.websocket.model.TickerUpdate;
import com.example.crypticbe.publicmarketdata.websocket.model.WebsocketEvent;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import org.springframework.core.annotation.Order;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.HashSet;
import java.util.Set;

public class BinanceFrontendWebSocketClientHandler extends TextWebSocketHandler {

    private ConcurrentHashMap<String, BinanceFrontendWebSocketClientConnection> clients = new ConcurrentHashMap<>();
    private Set<String> allSubscribedSymbols = new HashSet<>();
    private ObjectMapper objectMapper = new ObjectMapper();
    private Gson gson = new Gson();

    private BinanceMasterWebSocketMessageHandler binanceMasterWebSocketMessageHandler;

    private static BinanceFrontendWebSocketClientHandler instance = null;

    private BinanceFrontendWebSocketClientHandler() {
        this.binanceMasterWebSocketMessageHandler = BinanceMasterWebSocketMessageHandler.getInstance();
        allSubscribedSymbols.add("btcusdt");
    }

    public static synchronized BinanceFrontendWebSocketClientHandler getInstance() {
        if (instance == null) {
            instance = new BinanceFrontendWebSocketClientHandler();
        }
        return instance;
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        clients.put(session.getId(), new BinanceFrontendWebSocketClientConnection(session));
    }

    @Override
    public void handleTextMessage(WebSocketSession session, TextMessage message) throws InterruptedException, IOException {
        BinanceFrontendWebSocketClientConnection clientConnection = clients.get(session.getId());

        JsonNode jsonMessage = objectMapper.readTree(message.getPayload());
        String event = jsonMessage.get("event").asText();
        String symbol = jsonMessage.get("symbol").asText().toLowerCase().replace("_", "");

        if ("subscribe".equalsIgnoreCase(event)) {
            clientConnection.subscribeSymbol(symbol, allSubscribedSymbols);
            //need to pass all symbols here and re send all subscribe requests together
            binanceMasterWebSocketMessageHandler.subscribe(symbol);
            session.sendMessage(new TextMessage(gson.toJson(new WebsocketEvent("Binance", symbol, "Subscribe"))));
        } else if ("unsubscribe".equalsIgnoreCase(event)) {
            clientConnection.unsubscribeSymbol(symbol, allSubscribedSymbols);
            if (!"bnbbtc".equals(symbol) && !isSymbolSubscribedByAnyClient(symbol)) {
                binanceMasterWebSocketMessageHandler.unsubscribe(symbol);
            }
            session.sendMessage(new TextMessage(gson.toJson(new WebsocketEvent("Binance", symbol, "Unsubscribe"))));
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
            String stream = jsonMessage.get("stream").asText().split("@")[1];
            switch (stream) {
                case "trade":
                    parsedMessage = gson.toJson(MarketTradesUpdate.parseBinanceMarketTrade(jsonMessage.toString()));
                    break;
                case "ticker":
                    parsedMessage = gson.toJson(TickerUpdate.parseBinanceSymbolTicker(jsonMessage.toString()));
                    break;
                case "depth":
                    parsedMessage = gson.toJson(OrderBookUpdate.parseBinanceOrderBookUpdate(jsonMessage.toString()));
                    break;
            }
            JsonNode dataNode = jsonMessage.get("data");
            if (dataNode != null) {
                symbol = dataNode.get("s").asText().toLowerCase();
            }
        } catch (Exception e){
            System.out.println("Problem in parsing binance message: " + jsonMessage + ", reason: "+ e.getMessage());
        }


        for (BinanceFrontendWebSocketClientConnection clientConnection : clients.values()) {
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
        for (BinanceFrontendWebSocketClientConnection clientConnection : clients.values()) {
            if (clientConnection.getSubscriptionSymbols().contains(symbol)) {
                return true;
            }
        }
        return false;
    }
}