package com.example.crypticbe.publicmarketdata.http.kucoin.model;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import lombok.Data;

import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.List;

@Data
public class SpotFills {

    private String symbol;
    private String tradeId;
    private String orderId;
    private String counterOrderId;
    private String side;
    private String liquidity;
    private boolean forceTaker;
    private String price;
    private String size;
    private String funds;
    private String fee;
    private String feeRate;
    private String feeCurrency;
    private String stop;
    private String tradeType;
    private String type;
    private long createdAt;

    public static List<SpotOrder> parseFills(String json) {
        Gson gson = new Gson();
        Type listType = new TypeToken<List<SpotFills>>() {}.getType();
        String itemsJson = gson.fromJson(json, JsonObject.class).getAsJsonObject("data").getAsJsonArray("items").toString();
        return gson.fromJson(itemsJson, listType);
    }



}
