# Iris Crypto Market Data Platform

Iris Crypto MDP connects to major exchanges such as Binance, Gate.io and Kucoin to display real time orderbook, trades and ohlc data. Features embedded TradingView charts for chart analysis.

## Features

- Real-time market data streaming via WebSocket
- Multi-exchange support:
    - Binance
    - KuCoin
    - Gate.io
- Order book monitoring
- Ticker updates with 24-hour statistics
- Unified symbol format (BASE_QUOTE) across exchanges

## Overview
![Iris Crypto MDP Screenshot](/docs/images/mdp-home.png)

## Technology Stack

### Backend (mdp-server)
- Java 17
- Spring Boot 3.1.2
- WebSocket support
- Apache Kafka for message streaming
- Lombok for reducing boilerplate code
- GSON for JSON processing

### Frontend (mdp-gui)
- React.js
- WebSocket client implementation
- Custom UI components

## Getting Started

### Prerequisites
- Java 17 or higher
- Maven
- Node.js and npm

### Installation & Setup

1. Clone the repository:
```bash
git clone [repository-url]
```

2. Backend Setup:
```bash
cd mdp-server
mvn clean install
mvn spring-boot:run
```
The server will start on `http://localhost:8081`

3. Frontend Setup:
```bash
cd mdp-gui
npm install
npm start
```
The server will start on `http://localhost:3000`

## API Documentation

### WebSocket Endpoints

- Binance: `ws://localhost:8081/binance`
- KuCoin: `ws://localhost:8081/kucoin`
- GateIO: `ws://localhost:8081/gateio`

### WebSocket Subscribe Format
```json
{
    "symbol": "BTC_USDT",
    "event": "subscribe"
}
```

## Message Types

### TickerUpdate
Represents 24-hour ticker data for a trading pair.
```json
{
  "messageType": "tickerUpdate",
  "timestamp": 1703743292878,
  "exchange": "Binance",
  "symbol": "BTC_USDT",
  "close": 42389.50,
  "high24H": 42500.00,
  "low24H": 41800.00,
  "quoteVolume24H": 1074.21040671,
  "baseVolume24H": 148285.331,
  "changePercentage24H": 2.5
}
```

### OrderBookUpdate
Represents the current state of the order book for a trading pair.
```json
{
  "messageType": "orderBookUpdate",
  "symbol": "BTC_USDT",
  "exchange": "Binance",
  "bids": [
    {
      "price": 42389.50,
      "amount": 1.25
    }
  ],
  "asks": [
    {
      "price": 42390.00,
      "amount": 0.75
    }
  ]
}
```

### MarketTradesUpdate
Represents real-time trade execution data.
```json
{
  "messageType": "marketTradesUpdate",
  "exchange": "Binance",
  "timestamp": 1703743292878,
  "symbol": "BTC_USDT",
  "amount": 0.12,
  "price": 42389.50,
  "side": "buy"
}
```

### WebsocketEvent
Represents websocket connection events and subscription updates.
```json
{
  "messageType": "websocketEvent",
  "exchange": "Binance",
  "symbol": "BTC_USDT",
  "event": "subscribe"
}
```


