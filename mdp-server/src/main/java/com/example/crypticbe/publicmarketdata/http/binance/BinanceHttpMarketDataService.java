package com.example.crypticbe.publicmarketdata.http.binance;


import com.example.crypticbe.publicmarketdata.http.binance.model.Binance24HTickerPriceChange;
import com.example.crypticbe.publicmarketdata.websocket.model.MarketTradesUpdate;
import com.example.crypticbe.publicmarketdata.websocket.model.TickerUpdate;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import jakarta.annotation.PostConstruct;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class BinanceHttpMarketDataService {

    private final String baseUrl = "https://data-api.binance.vision";

    private final ObjectMapper objectMapper;

    private Gson gson = new Gson();

    private final BinanceHttpClient binanceHttpClient;
    private final ConcurrentMap<String, Binance24HTickerPriceChange> binance24HTickerDataCached;

    private final ConcurrentSkipListSet<String> binanceSymbolList;

    public BinanceHttpMarketDataService() {
        this.binance24HTickerDataCached = new ConcurrentHashMap<>();
        this.binanceHttpClient = new BinanceHttpClient(baseUrl);
        this.objectMapper = new ObjectMapper();
        this.binanceSymbolList = new ConcurrentSkipListSet<>();
    }



    @PostConstruct
    @Scheduled(fixedRate = 60000)
    public void fetchBinance24HTickerData() {
        String endpoint = "/api/v3/ticker/24hr";
        try {
            String result = binanceHttpClient.getWithMultipleQueryParam(endpoint, new String[]{}, new String[]{});
            List<Binance24HTickerPriceChange> newData = objectMapper.readValue(result, new TypeReference<>() {});
            ConcurrentMap<String, Binance24HTickerPriceChange> newMap = newData.stream().collect(Collectors.toConcurrentMap(Binance24HTickerPriceChange::getSymbol, Function.identity()));            this.binance24HTickerDataCached.clear();
            this.binance24HTickerDataCached.putAll(newMap);

            // Updating the symbol list
            this.binanceSymbolList.clear();
            this.binanceSymbolList.addAll(newMap.keySet());
        } catch (IOException | URISyntaxException e) {
            System.out.println("Error fetching data from Binance: " +  e);
        }
    }

    public Binance24HTickerPriceChange getBySymbol(String symbol) {
        return binance24HTickerDataCached.get(symbol);
    }

    public List<String> getBinanceSymbolList(){
        return binanceSymbolList.stream().toList();
    }



    public String getBinanceMarketTrades(String symbol) throws IOException, URISyntaxException {

        String endpoint = "/api/v3/trades";
        String result = binanceHttpClient.getWithMultipleQueryParam(endpoint, new String[]{"symbol", "limit"}, new String[]{symbol.replaceFirst("_", ""), "20"});
        System.out.println(result);
        return gson.toJson(MarketTradesUpdate.parseBinanceMarketTradesListREST(result, symbol));

    }

    public String getBinance24HTickerPriceChangeBySymbol(String symbol) throws IOException, URISyntaxException {

        String endpoint = "/api/v3/ticker/24hr";
        String result = binanceHttpClient.getWithMultipleQueryParam(endpoint, new String[]{"symbol"}, new String[]{symbol.replaceFirst("_", "")});
        return gson.toJson(TickerUpdate.parseBinanceSymbolTickerREST(result));

    }


    public static void main(String[] args) {
//        BinanceHttpMarketDataService service = new BinanceHttpMarketDataService(binance24HTickerDataCached);
//        try {
//            service.getBinanceMarketTrades("BNBBTC");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        } catch (URISyntaxException e) {
//            throw new RuntimeException(e);
//        }
    }




}
