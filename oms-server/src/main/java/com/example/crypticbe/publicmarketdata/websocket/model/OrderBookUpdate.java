package com.example.crypticbe.publicmarketdata.websocket.model;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class OrderBookUpdate {

    private String messageType;

    private String symbol;
    private String exchange;
    private List<OrderSizeAndPrice> bids;
    private List<OrderSizeAndPrice> asks;

    @Data
    static class OrderSizeAndPrice {
        double price;
        float amount;
    }

    private OrderBookUpdate() {
        this.messageType = "orderBookUpdate";
    }


    public static OrderBookUpdate parseBinanceOrderBookUpdate(String message) {
        JsonObject jsonObject = JsonParser.parseString(message).getAsJsonObject();
        JsonObject data = jsonObject.getAsJsonObject("data");

        OrderBookUpdate orderBookUpdate = new OrderBookUpdate();
        orderBookUpdate.setSymbol(data.get("s").getAsString());

        // Parsing bids
        JsonArray bidsJson = data.getAsJsonArray("b");
        List<OrderSizeAndPrice> bids = new ArrayList<>();
        for (int i = 0; i < bidsJson.size(); i++) {
            JsonArray bid = bidsJson.get(i).getAsJsonArray();
            OrderSizeAndPrice orderBid = new OrderSizeAndPrice();
            orderBid.setPrice(Double.parseDouble(bid.get(0).getAsString()));
            orderBid.setAmount(Float.parseFloat(bid.get(1).getAsString()));
            bids.add(orderBid);
        }
        orderBookUpdate.setBids(bids);

        // Parsing asks
        JsonArray asksJson = data.getAsJsonArray("a");
        List<OrderSizeAndPrice> asks = new ArrayList<>();
        for (int i = 0; i < asksJson.size(); i++) {
            JsonArray ask = asksJson.get(i).getAsJsonArray();
            OrderSizeAndPrice orderAsk = new OrderSizeAndPrice();
            orderAsk.setPrice(Double.parseDouble(ask.get(0).getAsString()));
            orderAsk.setAmount(Float.parseFloat(ask.get(1).getAsString()));
            asks.add(orderAsk);
        }
        orderBookUpdate.setAsks(asks);
        orderBookUpdate.setExchange("Binance");

        return orderBookUpdate;
    }

    public static OrderBookUpdate parseKucoinOrderBookUpdate(String message) {
        JsonObject jsonObject = JsonParser.parseString(message).getAsJsonObject();
        JsonObject data = jsonObject.getAsJsonObject("data");

        String topic = jsonObject.get("topic").getAsString();
        // Extract symbol from the topic. Assuming topic format is "/spotMarket/level2Depth5:SYMBOL"
        String symbol = topic.split(":")[1];

        OrderBookUpdate orderBookUpdate = new OrderBookUpdate();
        orderBookUpdate.setSymbol(symbol);

        // Parsing asks
        JsonArray asksJson = data.getAsJsonArray("asks");
        List<OrderSizeAndPrice> asks = new ArrayList<>();
        for (int i = 0; i < asksJson.size(); i++) {
            JsonArray ask = asksJson.get(i).getAsJsonArray();
            OrderSizeAndPrice orderAsk = new OrderSizeAndPrice();
            orderAsk.setPrice(Double.parseDouble(ask.get(0).getAsString()));
            orderAsk.setAmount(Float.parseFloat(ask.get(1).getAsString()));
            asks.add(orderAsk);
        }
        orderBookUpdate.setAsks(asks);

        // Parsing bids
        JsonArray bidsJson = data.getAsJsonArray("bids");
        List<OrderSizeAndPrice> bids = new ArrayList<>();
        for (int i = 0; i < bidsJson.size(); i++) {
            JsonArray bid = bidsJson.get(i).getAsJsonArray();
            OrderSizeAndPrice orderBid = new OrderSizeAndPrice();
            orderBid.setPrice(Double.parseDouble(bid.get(0).getAsString()));
            orderBid.setAmount(Float.parseFloat(bid.get(1).getAsString()));
            bids.add(orderBid);
        }
        orderBookUpdate.setBids(bids);
        orderBookUpdate.setExchange("Kucoin");

        return orderBookUpdate;
    }

    public static OrderBookUpdate parseGateioOrderBookUpdate(String message) {
        JsonObject jsonObject = JsonParser.parseString(message).getAsJsonObject();
        JsonObject result = jsonObject.getAsJsonObject("result");

        OrderBookUpdate orderBookUpdate = new OrderBookUpdate();
        orderBookUpdate.setSymbol(result.get("s").getAsString());

        // Parsing asks
        JsonArray asksJson = result.getAsJsonArray("asks");
        List<OrderSizeAndPrice> asks = new ArrayList<>();
        for (int i = 0; i < asksJson.size(); i++) {
            JsonArray ask = asksJson.get(i).getAsJsonArray();
            OrderSizeAndPrice orderAsk = new OrderSizeAndPrice();
            orderAsk.setPrice(Double.parseDouble(ask.get(0).getAsString()));
            orderAsk.setAmount(Float.parseFloat(ask.get(1).getAsString()));
            asks.add(orderAsk);
        }
        orderBookUpdate.setAsks(asks);

        // Parsing bids
        JsonArray bidsJson = result.getAsJsonArray("bids");
        List<OrderSizeAndPrice> bids = new ArrayList<>();
        for (int i = 0; i < bidsJson.size(); i++) {
            JsonArray bid = bidsJson.get(i).getAsJsonArray();
            OrderSizeAndPrice orderBid = new OrderSizeAndPrice();
            orderBid.setPrice(Double.parseDouble(bid.get(0).getAsString()));
            orderBid.setAmount(Float.parseFloat(bid.get(1).getAsString()));
            bids.add(orderBid);
        }
        orderBookUpdate.setBids(bids);
        orderBookUpdate.setExchange("Gateio");

        return orderBookUpdate;
    }


}
