package com.example.crypticbe.publicmarketdata.http.gateio;

import com.example.crypticbe.publicmarketdata.http.binance.BinanceHttpClient;
import com.example.crypticbe.publicmarketdata.websocket.model.MarketTradesUpdate;
import com.example.crypticbe.publicmarketdata.websocket.model.TickerUpdate;
import com.google.gson.Gson;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URISyntaxException;


@Service
public class GateioHttpMarketDataService {

    private final String baseUrl = "https://api.gateio.ws/api/v4";

    private final GateioHttpClient gateioHttpClient;

    public GateioHttpMarketDataService() {
        this.gateioHttpClient = new GateioHttpClient(baseUrl);
    }

    private Gson gson = new Gson();

    public String getGateioMarketTrades(String symbol) throws IOException, URISyntaxException {

        String endpoint = "/spot/trades";
        String result = gateioHttpClient.getWithMultipleQueryParam(endpoint, new String[]{"currency_pair", "limit"}, new String[]{symbol, "20"});
        System.out.println(result);
        return gson.toJson(MarketTradesUpdate.parseGateioMarketTradesListREST(result, symbol));

    }

    public String getGateio24HTickerPriceChange(String symbol) throws IOException, URISyntaxException {

        String endpoint = "/spot/tickers";
        String result = gateioHttpClient.getWithMultipleQueryParam(endpoint, new String[]{"currency_pair"}, new String[]{symbol});
        return gson.toJson(TickerUpdate.parseGateioSymbolTickerREST(result));

    }

    public static void main(String[] args) throws IOException, URISyntaxException {
        GateioHttpMarketDataService service = new GateioHttpMarketDataService();
        service.getGateio24HTickerPriceChange("BTC_USDT");
        service.getGateioMarketTrades("BTC_USDT");
    }


}
