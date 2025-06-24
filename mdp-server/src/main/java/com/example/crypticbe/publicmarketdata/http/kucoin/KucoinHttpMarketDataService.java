package com.example.crypticbe.publicmarketdata.http.kucoin;

import com.example.crypticbe.publicmarketdata.http.kucoin.model.SpotAccounts;
import com.example.crypticbe.publicmarketdata.http.kucoin.model.SpotFills;
import com.example.crypticbe.publicmarketdata.http.kucoin.model.SpotNewOrder;
import com.example.crypticbe.publicmarketdata.http.kucoin.model.SpotOrder;
import com.example.crypticbe.publicmarketdata.websocket.model.MarketTradesUpdate;
import com.example.crypticbe.publicmarketdata.websocket.model.TickerUpdate;
import com.google.gson.Gson;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URISyntaxException;


@Service
public class KucoinHttpMarketDataService {

    private final String baseUrl = "https://api.kucoin.com";

    private final KucoinHttpClient kucoinHttpClient;

    private Gson gson = new Gson();

    public KucoinHttpMarketDataService() {
        this.kucoinHttpClient = new KucoinHttpClient(baseUrl);
    }

    public String getKucoinMarketTrades(String symbol) throws IOException, URISyntaxException {

        String endpoint = "/api/v1/market/histories";
        String result = kucoinHttpClient.getWithMultipleQueryParam(endpoint, new String[]{"symbol"}, new String[]{symbol.replaceFirst("_", "-")});
        System.out.println(result);
        return gson.toJson(MarketTradesUpdate.parseKucoinMarketTradesListREST(result, symbol));

    }

    public String getKucoin24HTickerPriceChange(String symbol) throws IOException, URISyntaxException {

        String endpoint = "/api/v1/market/stats";
        String result = kucoinHttpClient.getWithMultipleQueryParam(endpoint, new String[]{"symbol"}, new String[]{symbol.replaceFirst("_", "-")});
        System.out.println(result);
        return gson.toJson(TickerUpdate.parseKucoinSymbolTickerREST(result));

    }

    public String getOrderList(String symbol) throws Exception {

        String endpoint = "/api/v1/orders";
        String result = kucoinHttpClient.getWithMultipleQueryParamAuthenticated(endpoint, new String[]{}, new String[]{});
        System.out.println(result);
        return gson.toJson(SpotOrder.parseOrders(result));

    }

    public String getFillsList(String symbol) throws Exception {

        String endpoint = "/api/v1/fills";
        String result = kucoinHttpClient.getWithMultipleQueryParamAuthenticated(endpoint, new String[]{}, new String[]{});
        System.out.println(result);
        return gson.toJson(SpotFills.parseFills(result));

    }

    public String getSpotAccounts(String symbol) throws Exception {

        String endpoint = "/api/v1/accounts";
        String result = kucoinHttpClient.getWithMultipleQueryParamAuthenticated(endpoint, new String[]{}, new String[]{});
        System.out.println(result);
        return gson.toJson(SpotAccounts.parseAccounts(result));


    }

    private String postSpotOrder(SpotNewOrder newOrder) throws Exception {
        String endpoint = "/api/v1/orders";
        String result = kucoinHttpClient.postWithMultipleBodyParamAuthenticated(endpoint, newOrder.toJsonString());
        System.out.println(result);
        return gson.toJson(SpotAccounts.parseAccounts(result));
    }







    public static void main(String[] args) throws Exception {

        KucoinHttpMarketDataService service = new KucoinHttpMarketDataService();
//        service.getKucoinMarketTrades("BTC-USDT");
//        service.getKucoin24HTickerPriceChange("BTC-USDT");
//
//        service.getOrderList("");
//        service.getFillsList("");

        service.getSpotAccounts("");

    }



}
