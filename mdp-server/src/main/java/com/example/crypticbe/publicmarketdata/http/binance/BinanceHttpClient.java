package com.example.crypticbe.publicmarketdata.http.binance;

import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.apache.hc.client5.http.utils.*;

import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.HttpEntity;
import org.apache.hc.core5.http.ParseException;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.apache.hc.core5.net.URIBuilder;
import org.springframework.stereotype.Component;


import java.io.IOException;
import java.net.URISyntaxException;

public class BinanceHttpClient {

    private final CloseableHttpClient httpClient;

    private final String baseUrl;

    public BinanceHttpClient(String baseUrl) {
        this.httpClient = HttpClients.createDefault();
        this.baseUrl = baseUrl;
    }

    public String getWithMultipleQueryParam(String endpoint, String[] queryParamKeys, String[] queryParamValues) throws IOException, URISyntaxException {
        URIBuilder uriBuilder = new URIBuilder(baseUrl + endpoint);

        for (int i = 0; i < queryParamKeys.length; i++) {
            uriBuilder.addParameter(queryParamKeys[i], queryParamValues[i]);
        }

        HttpGet request = new HttpGet(uriBuilder.build());
        request.addHeader("Accept", "application/json");

        String responseBody;
        try (CloseableHttpResponse response = httpClient.execute(request)) {
            HttpEntity entity = response.getEntity();
            responseBody = EntityUtils.toString(entity);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        return responseBody;
    }


}
