package com.example.crypticbe.publicmarketdata.http.kucoin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("kucoin/public/marketdata")
public class KucoinHttpMarketDataController {

    private final KucoinHttpMarketDataService kucoinHttpMarketDataService;

    @Autowired
    public KucoinHttpMarketDataController(KucoinHttpMarketDataService kucoinHttpMarketDataService) {
        this.kucoinHttpMarketDataService = kucoinHttpMarketDataService;
    }

    @GetMapping("market-trades")
    public ResponseEntity<String> getKucoinMarketTrades(@RequestParam String symbol){

        try {
            String response = kucoinHttpMarketDataService.getKucoinMarketTrades(symbol);
            return new ResponseEntity<>(response, HttpStatusCode.valueOf(200));

        } catch (Exception e) {
            return new ResponseEntity<>("Internal Error Occurred: " + e.getMessage(), HttpStatusCode.valueOf(500));
        }

    }

    @GetMapping("ticker-24h-information")
    public ResponseEntity<String> getKucoin24HTickerPriceChange(@RequestParam String symbol){

        try {
            String response = kucoinHttpMarketDataService.getKucoin24HTickerPriceChange(symbol);
            return new ResponseEntity<>(response, HttpStatusCode.valueOf(200));

        } catch (Exception e) {
            return new ResponseEntity<>("Internal Error Occurred: " + e.getMessage(), HttpStatusCode.valueOf(500));
        }

    }




}
