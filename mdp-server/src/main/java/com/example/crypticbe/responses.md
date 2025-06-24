## Iris Websocket Documentation

### Subscribe/Unsubscribe to a symbol (any exchange)

```json
{
    "symbol": "BTC_USDT" // BASE_QUOTE
    "event": "subscribe" // subscribe/unsubscribe
}
```

**All Symbols should be passed as BASE_QUOTE (base currency underscore quote currency) in any REST/WS request**





### Binance
URL: <code>ws://localhost:8081/binance</code>

TickerUpdate
```json
{
  "messageType" : "tickerUpdate",
  "timestamp": 1703743292878,
  "exchange": "Binance",
  "symbol": "BNBBTC",
  "close": 0.007424,
  "high24H": 0.007582,
  "low24H": 0.006864,
  "quoteVolume24H": 1074.21040671,
  "baseVolume24H": 148285.331,
  "changePercentage24H": 7.86
}
```
OrderBookUpdate
```json
{
    "messageType" : "orderBookUpdate",
    "symbol": "BNBBTC",
    "exchange": "Binance",
    "bids": [
        {
            "price": 0.007423,
            "amount": 11.649
        },
        {
            "price": 0.007417,
            "amount": 11.146
        },
        {
            "price": 0.007413,
            "amount": 2.407
        },
        {
            "price": 0.007412,
            "amount": 8.725
        },
        {
            "price": 0.007411,
            "amount": 22.177
        },
        {
            "price": 0.007404,
            "amount": 5.835
        }
    ],
    "asks": [
        {
            "price": 0.007428,
            "amount": 1.348
        },
        {
            "price": 0.007429,
            "amount": 6.656
        },
        {
            "price": 0.007434,
            "amount": 4.94
        },
        {
            "price": 0.007435,
            "amount": 0.646
        },
        {
            "price": 0.007444,
            "amount": 6.068
        },
        {
            "price": 0.022284,
            "amount": 0.09
        }
    ]
}
```
MarketTradesUpdate
```json
{
    "messageType" : "marketTradesUpdate",
    "exchange": "Binance",
    "timestamp": 1703743169694,
    "symbol": "BNBBTC",
    "amount": 0.737,
    "price": 0.007425,
    "side": "sell"
}
```

### Gateio 
URL: <code>ws://localhost:8081/gateio</code>

TickerUpdate
```json
{
    "timestamp": 1703749577798,
    "exchange": "Gateio",
    "symbol": "BTC_USDT",
    "close": 42929.9,
    "high24H": 44400.0,
    "low24H": 41619.6,
    "quoteVolume24H": 2.28391298836201E8,
    "baseVolume24H": 5296.3029243227,
    "changePercentage24H": 1.0462
}
```
OrderBookUpdate
```json
{
    "symbol": "BTC_USDT",
    "exchange": "Gateio",
    "bids": [
        {
            "price": 43160.7,
            "amount": 0.27744
        },
        {
            "price": 43160.3,
            "amount": 0.00785
        },
        {
            "price": 43159.4,
            "amount": 4.0E-5
        },
        {
            "price": 43159.1,
            "amount": 6.0E-5
        },
        {
            "price": 43158.9,
            "amount": 0.00209
        },
        {
            "price": 43158.0,
            "amount": 1.2E-4
        },
        {
            "price": 43157.8,
            "amount": 0.35012
        },
        {
            "price": 43157.6,
            "amount": 0.35
        },
        {
            "price": 43157.5,
            "amount": 7.0E-5
        },
        {
            "price": 43157.3,
            "amount": 5.0E-5
        },
        {
            "price": 43156.2,
            "amount": 0.22273
        },
        {
            "price": 43155.3,
            "amount": 0.3712
        },
        {
            "price": 43154.4,
            "amount": 0.00375
        },
        {
            "price": 43154.3,
            "amount": 0.09741
        },
        {
            "price": 43152.8,
            "amount": 0.1431
        },
        {
            "price": 43152.7,
            "amount": 0.15777
        },
        {
            "price": 43152.2,
            "amount": 0.09741
        },
        {
            "price": 43151.4,
            "amount": 0.0054
        },
        {
            "price": 43150.9,
            "amount": 0.2353
        },
        {
            "price": 43150.8,
            "amount": 0.39208
        }
    ],
    "asks": [
        {
            "price": 43160.8,
            "amount": 1.58496
        },
        {
            "price": 43161.0,
            "amount": 0.35
        },
        {
            "price": 43161.2,
            "amount": 0.35
        },
        {
            "price": 43161.3,
            "amount": 0.04627
        },
        {
            "price": 43161.6,
            "amount": 0.2316
        },
        {
            "price": 43161.9,
            "amount": 0.00746
        },
        {
            "price": 43163.7,
            "amount": 1.2E-4
        },
        {
            "price": 43163.8,
            "amount": 0.00557
        },
        {
            "price": 43164.0,
            "amount": 0.42758
        },
        {
            "price": 43164.1,
            "amount": 0.71258
        },
        {
            "price": 43164.2,
            "amount": 0.3712
        },
        {
            "price": 43164.5,
            "amount": 0.37337
        },
        {
            "price": 43166.7,
            "amount": 0.00384
        },
        {
            "price": 43166.8,
            "amount": 0.07182
        },
        {
            "price": 43166.9,
            "amount": 0.11961
        },
        {
            "price": 43169.1,
            "amount": 0.09741
        },
        {
            "price": 43170.0,
            "amount": 0.32108
        },
        {
            "price": 43170.1,
            "amount": 0.02774
        },
        {
            "price": 43170.2,
            "amount": 0.4908
        },
        {
            "price": 43170.5,
            "amount": 0.23155
        }
    ]
}
```

MarketTradesUpdate
```json
{
  "exchange": "Gateio",
  "timestamp": 1703743450,
  "symbol": "BTC_USDT",
  "amount": 3.0E-5,
  "price": 43157.6,
  "side": "sell"
}
```

### Kucoin 
URL: <code>ws://localhost:8081/kucoin</code>


TickerUpdate
```json
{
  "timestamp": 1703749648249,
  "exchange": "Kucoin",
  "symbol": "ETH-USDT",
  "close": 2376.31,
  "high24H": 2445.44,
  "low24H": 2226.95,
  "quoteVolume24H": 1.6518227923456454E8,
  "baseVolume24H": 70270.05603375,
  "changePercentage24H": 0.0661
}
```

OrderBookUpdate
```json
{
  "symbol": "ETH-USDT",
  "exchange": "Kucoin",
  "bids": [
    {
      "price": 2376.35,
      "amount": 8.56666
    },
    {
      "price": 2376.32,
      "amount": 2.8101
    },
    {
      "price": 2376.27,
      "amount": 1.1076494
    },
    {
      "price": 2376.26,
      "amount": 1.1076494
    },
    {
      "price": 2376.25,
      "amount": 3.367209
    }
  ],
  "asks": [
    {
      "price": 2376.36,
      "amount": 7.2020855
    },
    {
      "price": 2376.37,
      "amount": 0.3390436
    },
    {
      "price": 2376.61,
      "amount": 0.4014443
    },
    {
      "price": 2376.62,
      "amount": 12.186987
    },
    {
      "price": 2376.63,
      "amount": 2.8125
    }
  ]
}
```

MarketTradesUpdate
```json
{
  "exchange": "Kucoin",
  "timestamp": 1703749650628000000,
  "symbol": "ETH-USDT",
  "amount": 0.4850283,
  "price": 2376.36,
  "side": "buy"
}
```
### REST endpoints for data fetching on component load

#### TickerUpdate   
URL: <code>localhost:8081/{exchange}/public/marketdata/ticker-24h-information</code>    
Request Parameter: 
```
symbol : string
```

#### MarketTradesUpdate
URL: <code>localhost:8081/{exchange}/public/marketdata/market-trades</code>    
Request Parameter:
```
symbol : string
```







