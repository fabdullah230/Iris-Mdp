package com.example.crypticbe.publicmarketdata.http.kucoin.model;


import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import lombok.Data;

import java.util.UUID;

@Data
public class SpotNewOrder {

    private UUID clientOid;
    private String side;
    private String symbol;
    private String type;
    private String remark;
    private String stp;

    //limit required
    private String price;
    private String size;
    private String timeInForce; //gtt
    //gtt required
    private long cancelAfter;
    //ioc/fok required
    private boolean postOnly;
    private boolean hidden;
    private boolean iceberg;
    //if iceberg true
    private String visibleSize;

    //market required
    //for market, either price or size can be there

    public String toJsonString() {
        Gson gson = new GsonBuilder().create();
        return gson.toJson(this);
    }




}
