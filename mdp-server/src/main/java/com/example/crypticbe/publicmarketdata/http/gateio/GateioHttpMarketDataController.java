package com.example.crypticbe.publicmarketdata.http.gateio;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("gateio/public/marketdata")
public class GateioHttpMarketDataController {

    private final GateioHttpMarketDataService gateioHttpMarketDataService;

    @Autowired
    public GateioHttpMarketDataController(GateioHttpMarketDataService gateioHttpMarketDataService) {
        this.gateioHttpMarketDataService = gateioHttpMarketDataService;
    }

    @GetMapping("market-trades")
    public ResponseEntity<String> getGateioMarketTrades(@RequestParam String symbol){

        try {
            String response = gateioHttpMarketDataService.getGateioMarketTrades(symbol);
            return new ResponseEntity<>(response, HttpStatusCode.valueOf(200));

        } catch (Exception e) {
            return new ResponseEntity<>("Internal Error Occurred: " + e.getMessage(), HttpStatusCode.valueOf(500));
        }

    }

    @GetMapping("ticker-24h-information")
    public ResponseEntity<String> getGateio24HTickerPriceChange(@RequestParam String symbol){

        try {
            String response = gateioHttpMarketDataService.getGateio24HTickerPriceChange(symbol);
            return new ResponseEntity<>(response, HttpStatusCode.valueOf(200));

        } catch (Exception e) {
            return new ResponseEntity<>("Internal Error Occurred: " + e.getMessage(), HttpStatusCode.valueOf(500));
        }

    }
}
