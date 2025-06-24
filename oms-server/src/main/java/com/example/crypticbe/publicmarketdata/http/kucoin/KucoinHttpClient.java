package com.example.crypticbe.publicmarketdata.http.kucoin;

import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.HttpEntity;
import org.apache.hc.core5.http.ParseException;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.apache.hc.core5.net.URIBuilder;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Base64;

public class KucoinHttpClient {

    private final CloseableHttpClient httpClient;
    private final String baseUrl;
    private final String apiKey;
    private final String apiSecret;
    private final String apiPassphrase;

    public KucoinHttpClient(String baseUrl) {
        this.httpClient = HttpClients.createDefault();
        this.baseUrl = baseUrl;
        //VERY unsafe pls change asap this is for demo only
        this.apiKey = "65b3243d1848cc000186ad88";
        this.apiSecret = "5172a2bb-19c7-4d17-88d6-969946def714";
        this.apiPassphrase = "Fabdullah#230";


    }

    private String createSignature(String timestamp, String method, String endpoint, String body) throws Exception {
        String prehash = timestamp + method + endpoint + (body != null ? body : "");
        Mac sha256_HMAC = Mac.getInstance("HmacSHA256");
        SecretKeySpec secret_key = new SecretKeySpec(apiSecret.getBytes("UTF-8"), "HmacSHA256");
        sha256_HMAC.init(secret_key);
        byte[] hash = sha256_HMAC.doFinal(prehash.getBytes("UTF-8"));
        return Base64.getEncoder().encodeToString(hash);
    }

    private String createPassphrase() throws Exception {
        Mac sha256_HMAC = Mac.getInstance("HmacSHA256");
        SecretKeySpec secret_key = new SecretKeySpec(apiSecret.getBytes("UTF-8"), "HmacSHA256");
        sha256_HMAC.init(secret_key);
        byte[] hash = sha256_HMAC.doFinal(apiPassphrase.getBytes("UTF-8"));
        return Base64.getEncoder().encodeToString(hash);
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

    public String getWithMultipleQueryParamAuthenticated(String endpoint, String[] queryParamKeys, String[] queryParamValues) throws Exception {
        URIBuilder uriBuilder = new URIBuilder(baseUrl + endpoint);



        for (int i = 0; i < queryParamKeys.length; i++) {
            uriBuilder.addParameter(queryParamKeys[i], queryParamValues[i]);
        }


        long now = System.currentTimeMillis();
        String timestamp = String.valueOf(now);

        HttpGet request = new HttpGet(uriBuilder.build());
        request.addHeader("Accept", "application/json");
        request.addHeader("KC-API-SIGN", createSignature(timestamp, "GET", endpoint, null));
        request.addHeader("KC-API-TIMESTAMP", timestamp);
        request.addHeader("KC-API-KEY", apiKey);
        request.addHeader("KC-API-PASSPHRASE", createPassphrase());
        request.addHeader("KC-API-KEY-VERSION", "2");

        String responseBody;
        try (CloseableHttpResponse response = httpClient.execute(request)) {
            HttpEntity entity = response.getEntity();
            responseBody = EntityUtils.toString(entity);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        return responseBody;
    }


    public String postWithMultipleBodyParamAuthenticated(String endpoint, String body) throws Exception {
        URIBuilder uriBuilder = new URIBuilder(baseUrl + endpoint);


        long now = System.currentTimeMillis();
        String timestamp = String.valueOf(now);

        HttpGet request = new HttpGet(uriBuilder.build());
        request.addHeader("Accept", "application/json");
        request.addHeader("KC-API-SIGN", createSignature(timestamp, "POST", endpoint, body));
        request.addHeader("KC-API-TIMESTAMP", timestamp);
        request.addHeader("KC-API-KEY", apiKey);
        request.addHeader("KC-API-PASSPHRASE", createPassphrase());
        request.addHeader("KC-API-KEY-VERSION", "2");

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
