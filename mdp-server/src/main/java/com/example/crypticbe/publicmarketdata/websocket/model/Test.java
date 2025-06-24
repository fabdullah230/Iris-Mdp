package com.example.crypticbe.publicmarketdata.websocket.model;

import com.example.crypticbe.publicmarketdata.http.binance.BinanceHttpMarketDataService;
import com.example.crypticbe.publicmarketdata.http.gateio.GateioHttpMarketDataService;
import com.example.crypticbe.publicmarketdata.http.kucoin.KucoinHttpMarketDataService;
import com.google.gson.Gson;

import java.io.IOException;
import java.net.URISyntaxException;

public class Test {
    public static void main(String[] args) throws IOException, URISyntaxException {

        String binanceMessage =
                """
                                {
                                     "stream": "solbtc@depth",
                                     "data": {
                                         "e": "depthUpdate",
                                         "E": 1691597303061,
                                         "s": "SOLBTC",
                                         "U": 2702489468,
                                         "u": 2702489498,
                                         "b": [
                                             [
                                                 "0.00082370",
                                                 "16.90000000"
                                             ],
                                             [
                                                 "0.00082350",
                                                 "18.67000000"
                                             ],
                                             [
                                                 "0.00082340",
                                                 "96.94000000"
                                             ],
                                             [
                                                 "0.00082330",
                                                 "110.61000000"
                                             ],
                                             [
                                                 "0.00082300",
                                                 "0.59000000"
                                             ],
                                             [
                                                 "0.00082280",
                                                 "163.88000000"
                                             ],
                                             [
                                                 "0.00082260",
                                                 "115.86000000"
                                             ],
                                             [
                                                 "0.00082250",
                                                 "24.02000000"
                                             ],
                                             [
                                                 "0.00081950",
                                                 "7.04000000"
                                             ]
                                         ],
                                         "a": [
                                             [
                                                 "0.00082380",
                                                 "0.00000000"
                                             ],
                                             [
                                                 "0.00082390",
                                                 "16.70000000"
                                             ],
                                             [
                                                 "0.00082400",
                                                 "40.50000000"
                                             ],
                                             [
                                                 "0.00082420",
                                                 "19.15000000"
                                             ],
                                             [
                                                 "0.00082430",
                                                 "189.55000000"
                                             ],
                                             [
                                                 "0.00082440",
                                                 "1711.72000000"
                                             ]
                                         ]
                                     }
                                 }
                        """
                ;

        String gateioMessage =
                """
                                {
                                     "time": 1691598805,
                                     "time_ms": 1691598805121,
                                     "channel": "spot.order_book",
                                     "event": "update",
                                     "result": {
                                         "t": 1691598804960,
                                         "lastUpdateId": 14594237493,
                                         "s": "BTC_USDT",
                                         "bids": [
                                             [
                                                 "29731.8",
                                                 "1.48797"
                                             ],
                                             [
                                                 "29731.7",
                                                 "0.10095"
                                             ],
                                             [
                                                 "29730.9",
                                                 "0.036"
                                             ],
                                             [
                                                 "29730.7",
                                                 "0.0168"
                                             ],
                                             [
                                                 "29730.4",
                                                 "0.80909"
                                             ]
                                         ],
                                         "asks": [
                                             [
                                                 "29731.9",
                                                 "2.44088"
                                             ],
                                             [
                                                 "29732",
                                                 "1.07702"
                                             ],
                                             [
                                                 "29732.1",
                                                 "0.75"
                                             ],
                                             [
                                                 "29732.2",
                                                 "0.16826"
                                             ],
                                             [
                                                 "29733.2",
                                                 "0.8"
                                             ]
                                         ]
                                     }
                                 }
                        """
                ;

        String kucoinMessage =
                """
                                {
                                     "topic": "/spotMarket/level2Depth5:ETH-USDT",
                                     "type": "message",
                                     "data": {
                                         "asks": [
                                             [
                                                 "1847.65",
                                                 "7.9296107"
                                             ],
                                             [
                                                 "1847.75",
                                                 "1.785507"
                                             ],
                                             [
                                                 "1847.88",
                                                 "1.8"
                                             ],
                                             [
                                                 "1847.89",
                                                 "2.9083165"
                                             ],
                                             [
                                                 "1847.93",
                                                 "1.785507"
                                             ]
                                         ],
                                         "bids": [
                                             [
                                                 "1847.64",
                                                 "13.966594"
                                             ],
                                             [
                                                 "1847.63",
                                                 "0.8128845"
                                             ],
                                             [
                                                 "1847.58",
                                                 "1.59767"
                                             ],
                                             [
                                                 "1847.57",
                                                 "7.785507"
                                             ],
                                             [
                                                 "1847.49",
                                                 "0.5"
                                             ]
                                         ],
                                         "timestamp": 1691728551213
                                     },
                                     "subject": "level2"
                                 }
                        """
                ;

        Gson gson = new Gson();
//
//
//        System.out.println(gson.toJson(OrderBookUpdate.parseBinanceOrderBookUpdate(binanceMessage)));
//        System.out.println(OrderBookUpdate.parseGateioOrderBookUpdate(gateioMessage));
//        System.out.println(OrderBookUpdate.parseKucoinOrderBookUpdate(kucoinMessage));

        KucoinHttpMarketDataService service = new KucoinHttpMarketDataService();


//        System.out.println(gson.toJson(MarketTradesUpdate.parseKucoinMarketTradesListREST(service.getKucoinMarketTrades("BTC-USDT"), "BTC-USDT")));


//        service.getKucoin24HTickerPriceChange("BTC-USDT");


//        System.out.println(gson.toJson(TickerUpdate.parseKucoinSymbolTickerREST(service.getKucoin24HTickerPriceChange("BTC-USDT"))));

        BinanceHttpMarketDataService service1 = new BinanceHttpMarketDataService();

//        service1.getBinanceMarketTrades("BTCUSDT");
//        System.out.println(gson.toJson(MarketTradesUpdate.parseBinanceMarketTradesListREST(service1.getBinanceMarketTrades("BTCUSDT"), "BTCUSDT")));


//        System.out.println(gson.toJson(TickerUpdate.parseBinanceSymbolTickerREST(service1.getBinance24HTickerPriceChangeBySymbol("BTCUSDT"))));

        GateioHttpMarketDataService service2 = new GateioHttpMarketDataService();

        service2.getGateioMarketTrades("BTC_USDT");
        System.out.println(gson.toJson(MarketTradesUpdate.parseGateioMarketTradesListREST(service2.getGateioMarketTrades("BTC_USDT"), "BTC_USDT")));

//        System.out.println(gson.toJson(TickerUpdate.parseGateioSymbolTickerREST(service2.getGateio24HTickerPriceChange("BTC_USDT"))));




    }
}
