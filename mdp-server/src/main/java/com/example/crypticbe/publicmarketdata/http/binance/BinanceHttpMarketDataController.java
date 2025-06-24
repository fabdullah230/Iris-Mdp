package com.example.crypticbe.publicmarketdata.http.binance;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/binance/public/marketdata")
public class BinanceHttpMarketDataController {


    private final BinanceHttpMarketDataService binanceHttpMarketDataService;

    @Autowired
    public BinanceHttpMarketDataController(BinanceHttpMarketDataService binanceHttpMarketDataService) {
        this.binanceHttpMarketDataService = binanceHttpMarketDataService;
    }

    @GetMapping("symbol-list")
    public ResponseEntity<Object> getBinanceSymbolList(){
        try {
            return new ResponseEntity<>(binanceHttpMarketDataService.getBinanceSymbolList(), HttpStatusCode.valueOf(200));
        } catch (Exception e) {
            return new ResponseEntity<>("Internal Error Occurred: " + e.getMessage(), HttpStatusCode.valueOf(500));
        }
    }


    //gets last 20 trades, hardcoded in service class
    @GetMapping("market-trades")
    public ResponseEntity<String> getBinanceMarketTrades(@RequestParam String symbol){

        try {
            String response = binanceHttpMarketDataService.getBinanceMarketTrades(symbol);
            return new ResponseEntity<>(response, HttpStatusCode.valueOf(200));

        } catch (Exception e) {
            return new ResponseEntity<>("Internal Error Occurred: " + e.getMessage(), HttpStatusCode.valueOf(500));
        }

    }

    @GetMapping("ticker-24h-information")
    public ResponseEntity<String> getBinance24HTickerPriceChange(@RequestParam String symbol){

        try {
            String response = binanceHttpMarketDataService.getBinance24HTickerPriceChangeBySymbol(symbol);
            return new ResponseEntity<>(response, HttpStatusCode.valueOf(200));

        } catch (Exception e) {
            return new ResponseEntity<>("Internal Error Occurred: " + e.getMessage(), HttpStatusCode.valueOf(500));
        }

    }





}
