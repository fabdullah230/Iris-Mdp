package com.example.crypticbe.publicmarketdata.websocket.binance;

import org.springframework.web.socket.WebSocketSession;

import java.util.HashSet;
import java.util.Set;
public class BinanceFrontendWebSocketClientConnection {
    private WebSocketSession session;
    private Set<String> subscriptionSymbols;

    public BinanceFrontendWebSocketClientConnection(WebSocketSession session) {
        this.session = session;
        this.subscriptionSymbols = new HashSet<>();
    }

    public WebSocketSession getSession() {
        return session;
    }

    public Set<String> getSubscriptionSymbols() {
        return subscriptionSymbols;
    }

    public void subscribeSymbol(String symbol, Set<String> allSubscribedSymbols) {
        this.subscriptionSymbols.add(symbol);
        allSubscribedSymbols.add(symbol);
    }

    public void unsubscribeSymbol(String symbol, Set<String> allSubscribedSymbols) {
        this.subscriptionSymbols.remove(symbol);
        if (!anyOtherClientSubscribedTo(symbol, allSubscribedSymbols)) {
            allSubscribedSymbols.remove(symbol);
        }
    }

    private boolean anyOtherClientSubscribedTo(String symbol, Set<String> allSubscribedSymbols) {
        for (String subscribedSymbol : allSubscribedSymbols) {
            if (subscribedSymbol.equals(symbol)) {
                return true;
            }
        }
        return false;
    }
}
