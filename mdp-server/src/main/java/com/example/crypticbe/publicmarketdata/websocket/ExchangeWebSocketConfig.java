package com.example.crypticbe.publicmarketdata.websocket;

import com.example.crypticbe.publicmarketdata.websocket.binance.BinanceFrontendWebSocketClientHandler;
import com.example.crypticbe.publicmarketdata.websocket.gateio.GateioFrontendWebSocketClientHandler;
import com.example.crypticbe.publicmarketdata.websocket.kucoin.KucoinFrontendWebSocketClientHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

@Configuration
@EnableWebSocket
public class ExchangeWebSocketConfig implements WebSocketConfigurer {

    private final KucoinFrontendWebSocketClientHandler kucoinFrontendWebSocketClientHandler;

    @Autowired
    public ExchangeWebSocketConfig(KucoinFrontendWebSocketClientHandler kucoinFrontendWebSocketClientHandler) {
        this.kucoinFrontendWebSocketClientHandler = kucoinFrontendWebSocketClientHandler;
    }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(kucoinFrontendWebSocketClientHandler, "/kucoin").setAllowedOriginPatterns("*");
        registry.addHandler(GateioFrontendWebSocketClientHandler.getInstance(), "/gateio").setAllowedOriginPatterns("*");
        registry.addHandler(BinanceFrontendWebSocketClientHandler.getInstance(), "/binance").setAllowedOriginPatterns("*");
    }
}