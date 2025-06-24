package com.example.crypticbe.publicmarketdata.http.kucoin;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("kucoin/private/spot")
public class KucoinHttpSpotTradingController {
    private final KucoinHttpMarketDataService kucoinHttpMarketDataService;

    @Autowired
    public KucoinHttpSpotTradingController(KucoinHttpMarketDataService kucoinHttpMarketDataService) {
        this.kucoinHttpMarketDataService = kucoinHttpMarketDataService;
    }

    @GetMapping("all-orders")
    public ResponseEntity<String> getKucoinSpotOrders(){

        try {
            String response = kucoinHttpMarketDataService.getOrderList("");
            return new ResponseEntity<>(response, HttpStatusCode.valueOf(200));

        } catch (Exception e) {
            return new ResponseEntity<>("Internal Error Occurred: " + e.getMessage(), HttpStatusCode.valueOf(500));
        }

    }

    @GetMapping("all-fills")
    public ResponseEntity<String> getKucoinSpotFills(){

        try {
            String response = kucoinHttpMarketDataService.getFillsList("");
            return new ResponseEntity<>(response, HttpStatusCode.valueOf(200));

        } catch (Exception e) {
            return new ResponseEntity<>("Internal Error Occurred: " + e.getMessage(), HttpStatusCode.valueOf(500));
        }

    }

    @GetMapping("all-accounts")
    public ResponseEntity<String> getKucoinSpotAccounts(){

        try {
            String response = kucoinHttpMarketDataService.getSpotAccounts("");
            return new ResponseEntity<>(response, HttpStatusCode.valueOf(200));

        } catch (Exception e) {
            return new ResponseEntity<>("Internal Error Occurred: " + e.getMessage(), HttpStatusCode.valueOf(500));
        }

    }
}
