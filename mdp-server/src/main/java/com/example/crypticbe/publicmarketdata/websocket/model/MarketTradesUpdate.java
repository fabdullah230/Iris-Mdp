package com.example.crypticbe.publicmarketdata.websocket.model;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class MarketTradesUpdate {

    private String messageType;

    private String exchange;
    private long timestamp;
    private String symbol;
    private float amount;
    private double price;
    private String side;

    public MarketTradesUpdate(){
        this.messageType = "marketTradesUpdate";
    }

    public static MarketTradesUpdate parseKucoinMarketTrade(String message) {
        JsonObject jsonObject = JsonParser.parseString(message).getAsJsonObject();
        JsonObject data = jsonObject.getAsJsonObject("data");

        MarketTradesUpdate tradeUpdate = new MarketTradesUpdate();

        tradeUpdate.setExchange("Kucoin");
        tradeUpdate.setSymbol(data.get("symbol").getAsString());
        tradeUpdate.setSide(data.get("side").getAsString());
        tradeUpdate.setPrice(data.get("price").getAsDouble());
        tradeUpdate.setAmount(data.get("size").getAsFloat());
        tradeUpdate.setTimestamp(Long.parseLong(data.get("time").getAsString()));

        return tradeUpdate;
    }

    public static List<MarketTradesUpdate> parseKucoinMarketTradesListREST(String message, String symbol) {
        JsonObject jsonObject = JsonParser.parseString(message).getAsJsonObject();
        JsonArray dataArray = jsonObject.getAsJsonArray("data");

        List<MarketTradesUpdate> tradeUpdatesList = new ArrayList<>();

        // Start from the end of dataArray to get the most recent trades
        // and iterate backwards until we've added 30 trades or reach the beginning
        int count = 0;
        for (int i = dataArray.size() - 1; i >= 0 && count < 30; i--, count++) {
            JsonObject tradeObject = dataArray.get(i).getAsJsonObject();

            MarketTradesUpdate tradeUpdate = new MarketTradesUpdate();

            tradeUpdate.setExchange("Kucoin");
            tradeUpdate.setSymbol(symbol); // Set the symbol from the parameter
            tradeUpdate.setSide(tradeObject.get("side").getAsString());
            tradeUpdate.setPrice(tradeObject.get("price").getAsDouble());
            tradeUpdate.setAmount(tradeObject.get("size").getAsFloat());
            // Convert nanoseconds to milliseconds for the timestamp
            tradeUpdate.setTimestamp(tradeObject.get("time").getAsLong() / 1_000_000);

            tradeUpdatesList.add(0, tradeUpdate); // Add to the beginning to maintain the order
        }

        return tradeUpdatesList;
    }

    public static MarketTradesUpdate parseGateioMarketTrade(String message) {
        JsonObject jsonObject = JsonParser.parseString(message).getAsJsonObject();
        JsonObject result = jsonObject.getAsJsonObject("result");

        MarketTradesUpdate tradeUpdate = new MarketTradesUpdate();

        tradeUpdate.setExchange("Gateio");
        tradeUpdate.setSymbol(result.get("currency_pair").getAsString());
        tradeUpdate.setSide(result.get("side").getAsString());
        tradeUpdate.setPrice(result.get("price").getAsDouble());
        tradeUpdate.setAmount(result.get("amount").getAsFloat());
        tradeUpdate.setTimestamp(result.get("create_time").getAsLong());

        return tradeUpdate;
    }

    public static List<MarketTradesUpdate> parseGateioMarketTradesListREST(String message, String symbol) {
        JsonArray jsonArray = JsonParser.parseString(message).getAsJsonArray();

        List<MarketTradesUpdate> tradeUpdatesList = new ArrayList<>();

        for (JsonElement tradeElement : jsonArray) {
            JsonObject tradeObject = tradeElement.getAsJsonObject();

            MarketTradesUpdate tradeUpdate = new MarketTradesUpdate();

            tradeUpdate.setExchange("Gateio");
            tradeUpdate.setSymbol(symbol); // use the symbol passed as an argument
            tradeUpdate.setPrice(tradeObject.get("price").getAsDouble());
            tradeUpdate.setAmount(tradeObject.get("amount").getAsFloat());
            tradeUpdate.setSide(tradeObject.get("side").getAsString());
            // Use create_time_ms which is a more precise timestamp
            tradeUpdate.setTimestamp(Long.parseLong(tradeObject.get("create_time_ms").getAsString().split("\\.")[0]));

            tradeUpdatesList.add(tradeUpdate);
        }

        return tradeUpdatesList;
    }

    public static MarketTradesUpdate parseBinanceMarketTrade(String message) {
        JsonObject jsonObject = JsonParser.parseString(message).getAsJsonObject();
        JsonObject data = jsonObject.getAsJsonObject("data");

        MarketTradesUpdate tradeUpdate = new MarketTradesUpdate();

        tradeUpdate.setExchange("Binance");
        tradeUpdate.setSymbol(data.get("s").getAsString());
        tradeUpdate.setPrice(data.get("p").getAsDouble());
        tradeUpdate.setAmount(data.get("q").getAsFloat());
        tradeUpdate.setSide(data.get("m").getAsBoolean() ? "sell" : "buy");
        tradeUpdate.setTimestamp(data.get("T").getAsLong());

        return tradeUpdate;
    }

    public static List<MarketTradesUpdate> parseBinanceMarketTradesListREST(String message, String symbol) {
        JsonArray jsonArray = JsonParser.parseString(message).getAsJsonArray();

        List<MarketTradesUpdate> tradeUpdatesList = new ArrayList<>();

        for (JsonElement tradeElement : jsonArray) {
            JsonObject tradeObject = tradeElement.getAsJsonObject();

            MarketTradesUpdate tradeUpdate = new MarketTradesUpdate();

            tradeUpdate.setExchange("Binance");
            // Assume a symbol is provided or determined elsewhere as it's not in the individual trade object
            tradeUpdate.setSymbol(symbol); // Placeholder, replace with actual symbol if available
            tradeUpdate.setPrice(tradeObject.get("price").getAsDouble());
            tradeUpdate.setAmount(tradeObject.get("qty").getAsFloat());
            tradeUpdate.setSide(tradeObject.get("isBuyerMaker").getAsBoolean() ? "sell" : "buy");
            tradeUpdate.setTimestamp(tradeObject.get("time").getAsLong());

            tradeUpdatesList.add(tradeUpdate);
        }

        return tradeUpdatesList;
    }


}



