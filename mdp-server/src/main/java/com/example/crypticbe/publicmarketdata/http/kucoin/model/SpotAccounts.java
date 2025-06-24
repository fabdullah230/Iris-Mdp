package com.example.crypticbe.publicmarketdata.http.kucoin.model;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import lombok.Data;
import lombok.ToString;

import java.lang.reflect.Type;
import java.util.List;

@Data
@ToString
public class SpotAccounts {

    private String id;
    private String currency;
    private String type;
    private String balance;
    private String available;
    private String holds;

    public static List<SpotAccounts> parseAccounts(String json) {
        Gson gson = new Gson();
        Type listType = new TypeToken<List<SpotAccounts>>() {}.getType();
        String itemsJson = gson.fromJson(json, JsonObject.class).getAsJsonArray("data").toString();
        return gson.fromJson(itemsJson, listType);
    }

}
