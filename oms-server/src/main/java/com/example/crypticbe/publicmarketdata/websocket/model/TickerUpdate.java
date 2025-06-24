package com.example.crypticbe.publicmarketdata.websocket.model;


import com.google.gson.*;
import lombok.Data;

@Data
public class TickerUpdate {

    private String messageType;
    private long timestamp;
    private String exchange;
    private String symbol;
    private double close;
    private double high24H;
    private double low24H;
    private double quoteVolume24H;
    private double baseVolume24H;
    private double changePercentage24H;

    public TickerUpdate(){
        this.messageType = "tickerUpdate";
    }


    public static TickerUpdate parseKucoinSymbolTicker(String message) {
        JsonObject jsonObject = JsonParser.parseString(message).getAsJsonObject();
        JsonObject data = jsonObject.getAsJsonObject("data").getAsJsonObject("data");

        TickerUpdate tickerUpdate = new TickerUpdate();

        tickerUpdate.setTimestamp(data.get("datetime").getAsLong());
        tickerUpdate.setExchange("Kucoin");
        tickerUpdate.setSymbol(data.get("symbol").getAsString());
        tickerUpdate.setClose(data.get("lastTradedPrice").getAsDouble());
        tickerUpdate.setHigh24H(data.get("high").getAsDouble());
        tickerUpdate.setLow24H(data.get("low").getAsDouble());
        tickerUpdate.setQuoteVolume24H(data.get("volValue").getAsDouble());
        tickerUpdate.setBaseVolume24H(data.get("vol").getAsDouble());
        tickerUpdate.setChangePercentage24H(data.get("changeRate").getAsDouble());

        return tickerUpdate;
    }

    public static TickerUpdate parseKucoinSymbolTickerREST(String message) {
        JsonObject jsonObject = JsonParser.parseString(message).getAsJsonObject();
        JsonObject data = jsonObject.getAsJsonObject("data");

        TickerUpdate tickerUpdate = new TickerUpdate();

        tickerUpdate.setTimestamp(data.get("time").getAsLong());
        tickerUpdate.setExchange("Kucoin");
        tickerUpdate.setSymbol(data.get("symbol").getAsString());
        tickerUpdate.setClose(data.get("last").getAsDouble());
        tickerUpdate.setHigh24H(data.get("high").getAsDouble());
        tickerUpdate.setLow24H(data.get("low").getAsDouble());
        tickerUpdate.setQuoteVolume24H(data.get("volValue").getAsDouble());
        tickerUpdate.setBaseVolume24H(data.get("vol").getAsDouble());
        tickerUpdate.setChangePercentage24H(data.get("changeRate").getAsDouble() * 100); // Convert to percentage

        return tickerUpdate;
    }

    public static TickerUpdate parseBinanceSymbolTicker(String message) {
        JsonObject jsonObject = JsonParser.parseString(message).getAsJsonObject();
        JsonObject data = jsonObject.getAsJsonObject("data");

        TickerUpdate tickerUpdate = new TickerUpdate();

        tickerUpdate.setTimestamp(data.get("E").getAsLong());
        tickerUpdate.setExchange("Binance");
        tickerUpdate.setSymbol(data.get("s").getAsString());
        tickerUpdate.setClose(data.get("c").getAsDouble());
        tickerUpdate.setHigh24H(data.get("h").getAsDouble());
        tickerUpdate.setLow24H(data.get("l").getAsDouble());
        tickerUpdate.setQuoteVolume24H(data.get("q").getAsDouble());
        tickerUpdate.setBaseVolume24H(data.get("v").getAsDouble());
        tickerUpdate.setChangePercentage24H(data.get("P").getAsDouble());

        return tickerUpdate;
    }

    public static TickerUpdate parseBinanceSymbolTickerREST(String message) {
        JsonObject jsonObject = JsonParser.parseString(message).getAsJsonObject();

        TickerUpdate tickerUpdate = new TickerUpdate();

        tickerUpdate.setTimestamp(jsonObject.get("closeTime").getAsLong());
        tickerUpdate.setExchange("Binance");
        tickerUpdate.setSymbol(jsonObject.get("symbol").getAsString());
        tickerUpdate.setClose(jsonObject.get("lastPrice").getAsDouble());
        tickerUpdate.setHigh24H(jsonObject.get("highPrice").getAsDouble());
        tickerUpdate.setLow24H(jsonObject.get("lowPrice").getAsDouble());
        tickerUpdate.setQuoteVolume24H(jsonObject.get("quoteVolume").getAsDouble());
        tickerUpdate.setBaseVolume24H(jsonObject.get("volume").getAsDouble());
        tickerUpdate.setChangePercentage24H(jsonObject.get("priceChangePercent").getAsDouble());

        return tickerUpdate;
    }

    public static TickerUpdate parseGateioSymbolTickerREST(String message) {
        JsonElement jsonElement = JsonParser.parseString(message);
        JsonArray jsonArray = jsonElement.getAsJsonArray();
        JsonObject jsonObject = jsonArray.get(0).getAsJsonObject();

        TickerUpdate tickerUpdate = new TickerUpdate();

        tickerUpdate.setTimestamp(System.currentTimeMillis()); // Gate.io REST message may not contain a timestamp
        tickerUpdate.setExchange("Gateio");
        tickerUpdate.setSymbol(jsonObject.get("currency_pair").getAsString());
        tickerUpdate.setClose(jsonObject.get("last").getAsDouble());
        tickerUpdate.setHigh24H(jsonObject.get("high_24h").getAsDouble());
        tickerUpdate.setLow24H(jsonObject.get("low_24h").getAsDouble());
        tickerUpdate.setQuoteVolume24H(jsonObject.get("quote_volume").getAsDouble());
        tickerUpdate.setBaseVolume24H(jsonObject.get("base_volume").getAsDouble());
        tickerUpdate.setChangePercentage24H(jsonObject.get("change_percentage").getAsDouble());

        return tickerUpdate;
    }

    public static TickerUpdate parseGateioSymbolTicker(String message) {

        JsonObject jsonObject = JsonParser.parseString(message).getAsJsonObject();
        JsonObject result = jsonObject.getAsJsonObject("result");

        TickerUpdate tickerUpdate = new TickerUpdate();

        tickerUpdate.setTimestamp(jsonObject.get("time_ms").getAsLong());
        tickerUpdate.setExchange("Gateio");
        tickerUpdate.setSymbol(result.get("currency_pair").getAsString());
        tickerUpdate.setClose(result.get("last").getAsDouble());
        tickerUpdate.setChangePercentage24H(result.get("change_percentage").getAsDouble());
        tickerUpdate.setBaseVolume24H(result.get("base_volume").getAsDouble());
        tickerUpdate.setQuoteVolume24H(result.get("quote_volume").getAsDouble());
        tickerUpdate.setHigh24H(result.get("high_24h").getAsDouble());
        tickerUpdate.setLow24H(result.get("low_24h").getAsDouble());

        return tickerUpdate;
    }


}
