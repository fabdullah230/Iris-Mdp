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
public class SpotOrder {
    private String id;
    private String symbol;
    private String opType;
    private String type;
    private String side;
    private String price;
    private String size;
    private String funds;
    private String dealFunds;
    private String dealSize;
    private String fee;
    private String feeCurrency;
    private String stp;
    private String stop;
    private boolean stopTriggered;
    private String stopPrice;
    private String timeInForce;
    private boolean postOnly;
    private boolean hidden;
    private boolean iceberg;
    private String visibleSize;
    private int cancelAfter;
    private String channel;
    private String clientOid;
    private String remark;
    private String tags;
    private boolean isActive;
    private boolean cancelExist;
    private long createdAt;
    private String tradeType;
    // Add any other fields that are in your JSON data



    public static List<SpotOrder> parseOrders(String json) {
        Gson gson = new Gson();
        Type listType = new TypeToken<List<SpotOrder>>() {}.getType();
        String itemsJson = gson.fromJson(json, JsonObject.class).getAsJsonObject("data").getAsJsonArray("items").toString();
        return gson.fromJson(itemsJson, listType);
    }


// Usage example:

    public static void main(String[] args) {

        String json = "{\"code\":\"200000\",\"data\":{\"currentPage\":1,\"pageSize\":50,\"totalNum\":4,\"totalPage\":1,\"items\":[{\"id\":\"65ba063cbb0b600007959024\",\"symbol\":\"SOL-USDT\",\"opType\":\"DEAL\",\"type\":\"limit\",\"side\":\"buy\",\"price\":\"101\",\"size\":\"0.0495\",\"funds\":\"0\",\"dealFunds\":\"4.9995\",\"dealSize\":\"0.0495\",\"fee\":\"0.0049995\",\"feeCurrency\":\"USDT\",\"stp\":\"\",\"stop\":\"\",\"stopTriggered\":false,\"stopPrice\":\"0\",\"timeInForce\":\"GTC\",\"postOnly\":false,\"hidden\":false,\"iceberg\":false,\"visibleSize\":\"0\",\"cancelAfter\":0,\"channel\":\"WEB\",\"clientOid\":null,\"remark\":null,\"tags\":null,\"isActive\":false,\"cancelExist\":false,\"createdAt\":1706690108982,\"tradeType\":\"TRADE\"},{\"id\":\"65ba0480314f870007d41651\",\"symbol\":\"DOT-USDT\",\"opType\":\"DEAL\",\"type\":\"market\",\"side\":\"buy\",\"price\":\"0\",\"size\":\"0\",\"funds\":\"3\",\"dealFunds\":\"2.99986449\",\"dealSize\":\"0.4377\",\"fee\":\"0.00299986449\",\"feeCurrency\":\"USDT\",\"stp\":\"\",\"stop\":\"\",\"stopTriggered\":false,\"stopPrice\":\"0\",\"timeInForce\":\"GTC\",\"postOnly\":false,\"hidden\":false,\"iceberg\":false,\"visibleSize\":\"0\",\"cancelAfter\":0,\"channel\":\"WEB\",\"clientOid\":null,\"remark\":null,\"tags\":null,\"isActive\":false,\"cancelExist\":false,\"createdAt\":1706689664678,\"tradeType\":\"TRADE\"},{\"id\":\"65ba02d7cb58c00007779045\",\"symbol\":\"ETH-USDT\",\"opType\":\"DEAL\",\"type\":\"market\",\"side\":\"buy\",\"price\":\"0\",\"size\":\"0\",\"funds\":\"2\",\"dealFunds\":\"1.999913664\",\"dealSize\":\"0.0008556\",\"fee\":\"0.001999913664\",\"feeCurrency\":\"USDT\",\"stp\":\"\",\"stop\":\"\",\"stopTriggered\":false,\"stopPrice\":\"0\",\"timeInForce\":\"GTC\",\"postOnly\":false,\"hidden\":false,\"iceberg\":false,\"visibleSize\":\"0\",\"cancelAfter\":0,\"channel\":\"WEB\",\"clientOid\":null,\"remark\":null,\"tags\":null,\"isActive\":false,\"cancelExist\":false,\"createdAt\":1706689239071,\"tradeType\":\"TRADE\"},{\"id\":\"65ba027ccb58c0000776b692\",\"symbol\":\"BTC-USDT\",\"opType\":\"DEAL\",\"type\":\"market\",\"side\":\"buy\",\"price\":\"0\",\"size\":\"0\",\"funds\":\"2\",\"dealFunds\":\"1.999653005\",\"dealSize\":\"0.00004655\",\"fee\":\"0.001999653005\",\"feeCurrency\":\"USDT\",\"stp\":\"\",\"stop\":\"\",\"stopTriggered\":false,\"stopPrice\":\"0\",\"timeInForce\":\"GTC\",\"postOnly\":false,\"hidden\":false,\"iceberg\":false,\"visibleSize\":\"0\",\"cancelAfter\":0,\"channel\":\"WEB\",\"clientOid\":null,\"remark\":null,\"tags\":null,\"isActive\":false,\"cancelExist\":false,\"createdAt\":1706689148191,\"tradeType\":\"TRADE\"}]}}\n";

        String json2 = "{\"code\":\"200000\",\"data\":{\"currentPage\":1,\"pageSize\":50,\"totalNum\":4,\"totalPage\":1,\"items\":[{\"symbol\":\"SOL-USDT\",\"tradeId\":\"5460365973149703\",\"orderId\":\"65ba063cbb0b600007959024\",\"counterOrderId\":\"65ba0c564f63c900073819b6\",\"side\":\"buy\",\"liquidity\":\"maker\",\"forceTaker\":false,\"price\":\"101\",\"size\":\"0.0495\",\"funds\":\"4.9995\",\"fee\":\"0.0049995\",\"feeRate\":\"0.001\",\"feeCurrency\":\"USDT\",\"stop\":\"\",\"tradeType\":\"TRADE\",\"type\":\"limit\",\"createdAt\":1706691670000},{\"symbol\":\"DOT-USDT\",\"tradeId\":\"6900473959170049\",\"orderId\":\"65ba0480314f870007d41651\",\"counterOrderId\":\"65ba0480d7cf9e0007ee5ca7\",\"side\":\"buy\",\"liquidity\":\"taker\",\"forceTaker\":false,\"price\":\"6.8537\",\"size\":\"0.4377\",\"funds\":\"2.99986449\",\"fee\":\"0.00299986449\",\"feeRate\":\"0.001\",\"feeCurrency\":\"USDT\",\"stop\":\"\",\"tradeType\":\"TRADE\",\"type\":\"market\",\"createdAt\":1706689664000},{\"symbol\":\"ETH-USDT\",\"tradeId\":\"6288825689458689\",\"orderId\":\"65ba02d7cb58c00007779045\",\"counterOrderId\":\"65ba02c8cb532f000773f769\",\"side\":\"buy\",\"liquidity\":\"taker\",\"forceTaker\":false,\"price\":\"2337.44\",\"size\":\"0.0008556\",\"funds\":\"1.999913664\",\"fee\":\"0.001999913664\",\"feeRate\":\"0.001\",\"feeCurrency\":\"USDT\",\"stop\":\"\",\"tradeType\":\"TRADE\",\"type\":\"market\",\"createdAt\":1706689239000},{\"symbol\":\"BTC-USDT\",\"tradeId\":\"6900408924520449\",\"orderId\":\"65ba027ccb58c0000776b692\",\"counterOrderId\":\"65ba0240028c4c00071a2485\",\"side\":\"buy\",\"liquidity\":\"taker\",\"forceTaker\":false,\"price\":\"42957.1\",\"size\":\"0.00004655\",\"funds\":\"1.999653005\",\"fee\":\"0.001999653005\",\"feeRate\":\"0.001\",\"feeCurrency\":\"USDT\",\"stop\":\"\",\"tradeType\":\"TRADE\",\"type\":\"market\",\"createdAt\":1706689148000}]}}\n";
        System.out.println(SpotOrder.parseOrders(json));
        System.out.println(SpotFills.parseFills(json2));

        // Now you have a list of Order objects
    }
}