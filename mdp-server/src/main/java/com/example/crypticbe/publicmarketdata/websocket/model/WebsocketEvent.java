package com.example.crypticbe.publicmarketdata.websocket.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
public class WebsocketEvent {

    private String messageType;

    private String exchange;
    private String symbol;
    private String event;

    public WebsocketEvent(String exchange, String symbol, String event){
        this.messageType = "websocketEvent";
        this.event = event;
        this.exchange = exchange;
        this.symbol = symbol;
    }

}
