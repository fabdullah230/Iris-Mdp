package com.example.crypticbe.publicmarketdata.websocket.gateio;

import com.example.crypticbe.publicmarketdata.websocket.model.MarketTradesUpdate;
import com.example.crypticbe.publicmarketdata.websocket.model.OrderBookUpdate;
import com.example.crypticbe.publicmarketdata.websocket.model.TickerUpdate;
import com.example.crypticbe.publicmarketdata.websocket.model.WebsocketEvent;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.HashSet;
import java.util.Set;

public class GateioFrontendWebSocketClientHandler extends TextWebSocketHandler {

    private ConcurrentHashMap<String, GateioFrontendWebSocketClientConnection> clients = new ConcurrentHashMap<>();
    private Set<String> allSubscribedSymbols = new HashSet<>();
    private ObjectMapper objectMapper = new ObjectMapper();

    private Gson gson = new Gson();

    private GateioMasterWebSocketMessageHandler gateioMasterWebSocketMessageHandler;

    private static GateioFrontendWebSocketClientHandler instance = null;

    private GateioFrontendWebSocketClientHandler() {
        this.gateioMasterWebSocketMessageHandler = GateioMasterWebSocketMessageHandler.getInstance();
        allSubscribedSymbols.add("BTC_USDT");
    }

    public static synchronized GateioFrontendWebSocketClientHandler getInstance() {
        if (instance == null) {
            instance = new GateioFrontendWebSocketClientHandler();
        }
        return instance;
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        clients.put(session.getId(), new GateioFrontendWebSocketClientConnection(session));
    }

    @Override
    public void handleTextMessage(WebSocketSession session, TextMessage message) throws InterruptedException, IOException {
        GateioFrontendWebSocketClientConnection clientConnection = clients.get(session.getId());

        JsonNode jsonMessage = objectMapper.readTree(message.getPayload());
        String event = jsonMessage.get("event").asText();
        String symbol = jsonMessage.get("symbol").asText();

        if ("subscribe".equalsIgnoreCase(event)) {
            clientConnection.subscribeSymbol(symbol, allSubscribedSymbols);
            gateioMasterWebSocketMessageHandler.subscribe(symbol);
            session.sendMessage(new TextMessage(gson.toJson(new WebsocketEvent("Gateio", symbol, "Subscribe"))));
        } else if ("unsubscribe".equalsIgnoreCase(event)) {
            clientConnection.unsubscribeSymbol(symbol, allSubscribedSymbols);
            if (!"BTC_USDT".equals(symbol) && !isSymbolSubscribedByAnyClient(symbol)) {
                gateioMasterWebSocketMessageHandler.unsubscribe(symbol);
            }
            session.sendMessage(new TextMessage(gson.toJson(new WebsocketEvent("Gateio", symbol, "Unubscribe"))));
        }
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        clients.remove(session.getId());
        System.out.println(status.getReason());
    }

    public void handleKafkaMessage(JsonNode jsonMessage) {
        String symbol = "";
        String parsedMessage = "";

        try {

        if (jsonMessage.get("result").has("s")){
            symbol = jsonMessage.get("result").get("s").asText();
        } else if (jsonMessage.get("result").has("currency_pair")) {
            symbol = jsonMessage.get("result").get("currency_pair").asText();
        }




            String stream = jsonMessage.get("channel").asText().replaceFirst("spot.", "");
            switch (stream) {
                case "tickers":
                    parsedMessage = gson.toJson(TickerUpdate.parseGateioSymbolTicker(jsonMessage.toString()));
                    break;
                case "order_book":
                    parsedMessage = gson.toJson(OrderBookUpdate.parseGateioOrderBookUpdate(jsonMessage.toString()));
                    break;
                case "trades":
                    parsedMessage = gson.toJson(MarketTradesUpdate.parseGateioMarketTrade(jsonMessage.toString()));
            }
        } catch (Exception e) {
            System.out.println("Problem in parsing gateio message: " + jsonMessage + ", reason: "+ e.getMessage());
        }

        for (GateioFrontendWebSocketClientConnection clientConnection : clients.values()) {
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
        for (GateioFrontendWebSocketClientConnection clientConnection : clients.values()) {
            if (clientConnection.getSubscriptionSymbols().contains(symbol)) {
                return true;
            }
        }
        return false;
    }
}