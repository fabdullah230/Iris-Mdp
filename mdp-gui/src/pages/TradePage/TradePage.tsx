import { useState, useEffect, useRef } from "react";
import useWebSocket, { ReadyState } from "react-use-websocket"
import './TradePage.scss'
import Header from "../../components/Header/Header";
import TradingViewAdvancedChart from "../../components/TradingviewAdvancedChart/TradingViewAdvancedChart";
import MarketTrades from "../../components/MarketTrades/MarketTrades";
import Ticker from "../../components/Ticker/Ticker";
import OrderBook from "../../components/OrderBook/OrderBook";
import ManualTrade from "../../components/ManualTrade/ManualTrade";
import OrderTradeHistory from "../../components/OrderTradeHistory/OrderTradeHistory";
import ExchangeSymbolSelectorTicker from "../../components/ExchangeSymbolSelectorTicker/ExchangeSymbolSelectorTicker";
import SymbolSelector from "../../components/SymbolSelector/SymbolSelector";
import axios from "axios";
import { parse } from "path";

import binanceLogo from '../../assets/icons/binance.png'
import kuCoinLogo from '../../assets/icons/kucoin.png'
import gateIoLogo from '../../assets/icons/gateio.png'

interface TradePageProps {}

interface TickerData {
  last: number;
  changePercentage: number;
  baseVolume: number;
  quoteVolume: number;
  high24h: number;
  low24h: number;
}

interface MarketTradeData {
  id: number;
  timestamp: number;
  side: string;
  symbol: string;
  amount: number;
  price: number;
}

interface OrderBookData {
  bids: Bid[];
  asks: Ask[];
}

interface Bid {
  price: number;
  amount: number;
}

interface Ask {
  price: number;
  amount: number;
}

interface Exchange {
  id: number;
  label: string;
  value: string;
  symbol: string;
  icon: string;
}

const exchanges: Exchange[] = [
  {
    id: 1,
    label: 'Binance',
    value: 'binance',
    symbol: 'ETH_USDT',
    icon: binanceLogo
  },
  {
    id: 2,
    label: 'Kucoin',
    value: 'kucoin',
    symbol: 'ETH_USDT',
    icon: kuCoinLogo
  },
  {
    id: 3,
    label: 'Gateio',
    value: 'gateio',
    symbol: 'ETH_USDT',
    icon: gateIoLogo
  }
];

const initialTickerData: TickerData = {
  last: 0,
  changePercentage: 0,
  baseVolume: 0,
  quoteVolume: 0,
  high24h: 0,
  low24h: 0,
};

const TradePage: React.FunctionComponent<TradePageProps> = () => {
  const [selectedExchange, setSelectedExchange] = useState<Exchange>(exchanges[0]);
  const [selectedSymbol, setSelectedSymbol] = useState<string>(exchanges[0].symbol);

  const [marketTradesDataArray, setMarketTradesDataArray] = useState<MarketTradeData[]>([]);
  const [orderBookData, setOrderBookData] = useState<OrderBookData>();
  const [tickerData, setTickerData] = useState<TickerData>(initialTickerData);

  // Use useRef to store the WebSocket instance
  const websocketRef = useRef<WebSocket | null>(null);
  // Use useRef for persistent data that shouldn't trigger re-renders
  const marketTradeDataArrayRef = useRef<MarketTradeData[]>([]);
  const idCounterRef = useRef<number>(0);

  const WS_URL_BINANCE = "wss://localhost:8081/binance"
  const WS_URL_GATEIO = "wss://localhost:8081/gateio"
  const WS_URL_KUCOIN = "wss://localhost:8081/kucoin"

  const handleExchangeChange = (exchange: Exchange) => {
    setSelectedExchange(exchange);
  };

  const handleSymbolChange = (symbol: string) => {
    setSelectedSymbol(symbol);
  };

  const getTradeData = () => {
    if (selectedExchange.value === 'binance') {
      binanceApiCall();
    } else if (selectedExchange.value === 'gateio') {
      gateioApiCall();
    } else if (selectedExchange.value === 'kucoin') {
      kuCoinApiCall();
    }
  };

  const binanceApiCall = () => {
    console.log('Binance Api Call');

    // Close existing connection if any
    if (websocketRef.current && websocketRef.current.readyState === WebSocket.OPEN) {
      websocketRef.current.close();
    }

    websocketRef.current = new WebSocket(WS_URL_BINANCE);

    websocketRef.current.onopen = () => {
      console.log('Binance WebSocket opened');
      const subscriptionRequest = {
        event: 'subscribe',
        symbol: selectedSymbol,
      };
      websocketRef.current?.send(JSON.stringify(subscriptionRequest));
    };

    websocketRef.current.onmessage = (event) => {
      const parsedData = JSON.parse(event.data);
      try {
        if (parsedData) {
          if (parsedData.messageType === "orderBookUpdate") {
            console.log("Binance Order Book Update")
            const orderBookData = parseOrderBookData(parsedData);
            setOrderBookData(orderBookData);
          }
          if (parsedData.messageType === "tickerUpdate") {
            console.log("Binance Ticker Update")
            const tickerData = parseTickerData(parsedData)
            setTickerData(tickerData)
          }
          if (parsedData.messageType === "marketTradesUpdate") {
            console.log("Binance Market Trades Update")
            const marketTradesDataArray = parseMarketTradeData(parsedData)
            setMarketTradesDataArray(marketTradesDataArray)
          }
        }
      } catch(err) {
        console.error('Error processing Binance message:', err)
      }
    };

    websocketRef.current.onclose = () => {
      console.log('Binance webSocket connection closed');
    };

    websocketRef.current.onerror = (error) => {
      console.error('Binance WebSocket error:', error);
    };
  };

  const gateioApiCall = () => {
    console.log('Gateio Api Call');

    // Close existing connection if any
    if (websocketRef.current && websocketRef.current.readyState === WebSocket.OPEN) {
      websocketRef.current.close();
    }

    websocketRef.current = new WebSocket(WS_URL_GATEIO);

    websocketRef.current.onopen = () => {
      console.log('Gateio WebSocket opened');
      const subscriptionRequest = {
        event: 'subscribe',
        symbol: selectedSymbol,
      };
      websocketRef.current?.send(JSON.stringify(subscriptionRequest));
    };

    websocketRef.current.onmessage = (event) => {
      const parsedData = JSON.parse(event.data);
      try {
        if (parsedData) {
          if (parsedData.messageType === "orderBookUpdate") {
            console.log("Gateio Order Book Update")
            const orderBookData = parseOrderBookData(parsedData);
            setOrderBookData(orderBookData);
          }
          if (parsedData.messageType === "tickerUpdate") {
            console.log("Gateio Ticker Update")
            const tickerData = parseTickerData(parsedData)
            setTickerData(tickerData)
          }
          if (parsedData.messageType === "marketTradesUpdate") {
            console.log("Gateio Market Trades Update")
            const marketTradesDataArray = parseMarketTradeData(parsedData)
            setMarketTradesDataArray(marketTradesDataArray)
          }
        }
      } catch(err) {
        console.error('Error processing Gateio message:', err)
      }
    };

    websocketRef.current.onclose = () => {
      console.log('Gateio webSocket connection closed');
    };

    websocketRef.current.onerror = (error) => {
      console.error('Gateio WebSocket error:', error);
    };
  };

  const kuCoinApiCall = () => {
    console.log('KuCoin Api Call');

    // Close existing connection if any
    if (websocketRef.current && websocketRef.current.readyState === WebSocket.OPEN) {
      websocketRef.current.close();
    }

    websocketRef.current = new WebSocket(WS_URL_KUCOIN);

    websocketRef.current.onopen = () => {
      console.log('KuCoin WebSocket opened');
      const subscriptionRequest = {
        event: 'subscribe',
        symbol: selectedSymbol,
      };
      websocketRef.current?.send(JSON.stringify(subscriptionRequest));
    };

    websocketRef.current.onmessage = (event) => {
      const parsedData = JSON.parse(event.data);
      try {
        if (parsedData) {
          if (parsedData.messageType === "orderBookUpdate") {
            console.log("Kucoin Order Book Update")
            const orderBookData = parseOrderBookData(parsedData);
            setOrderBookData(orderBookData);
          }
          if (parsedData.messageType === "tickerUpdate") {
            console.log("Kucoin Ticker Update")
            const tickerData = parseTickerData(parsedData)
            setTickerData(tickerData)
          }
          if (parsedData.messageType === "marketTradesUpdate") {
            console.log("Kucoin Market Trades Update")
            const marketTradesDataArray = parseMarketTradeData(parsedData)
            setMarketTradesDataArray(marketTradesDataArray)
          }
        }
      } catch(err) {
        console.error('Error processing KuCoin message:', err)
      }
    };

    websocketRef.current.onclose = () => {
      console.log('KuCoin webSocket connection closed');
    };

    websocketRef.current.onerror = (error) => {
      console.error('KuCoin WebSocket error:', error);
    };
  };

  useEffect(() => {
    // Reset the market trade data when exchange changes
    marketTradeDataArrayRef.current = [];
    idCounterRef.current = 0;
    setMarketTradesDataArray([]);

    getTradeData();

    // Cleanup function
    return () => {
      if (websocketRef.current) {
        console.log('Cleaning up WebSocket connection');
        websocketRef.current.close();
        websocketRef.current = null;
      }
    };
  }, [selectedExchange.value, selectedSymbol]);

  // OrderBook data parser
  const parseOrderBookData = (data: { bids: { price: any; amount: any; }[]; asks: { price: any; amount: any; }[]; }): OrderBookData => {
    const orderBookData: OrderBookData = {
      bids: [],
      asks: [],
    };

    if (data.bids) {
      orderBookData.bids = data.bids.map((bid: { price: any; amount: any; }) => ({
        price: bid.price,
        amount: bid.amount,
      }));
    }

    if (data.asks) {
      orderBookData.asks = data.asks.map((ask: { price: any; amount: any; }) => ({
        price: ask.price,
        amount: ask.amount,
      }));
    }
    return orderBookData;
  };

  // MarketTradeData parser
  const parseMarketTradeData = (data: { timestamp: any; side: any; symbol: any; amount: any; price: any; }): MarketTradeData[] => {
    const marketTradeData: MarketTradeData = {
      id: idCounterRef.current,
      timestamp: data.timestamp,
      side: data.side,
      symbol: data.symbol,
      amount: data.amount,
      price: data.price,
    };

    marketTradeDataArrayRef.current.push(marketTradeData);
    idCounterRef.current += 1;

    if (marketTradeDataArrayRef.current.length > 50) {
      marketTradeDataArrayRef.current.shift(); // Remove the oldest trade from the beginning of the array
    }

    // Return a copy of the array to trigger re-render
    return [...marketTradeDataArrayRef.current];
  };

  // TickerData parser
  const parseTickerData = (data: any): TickerData => {
    const tickerData: TickerData = {
      last: data.close,
      changePercentage: data.changePercentage24H,
      baseVolume: data.baseVolume24H,
      quoteVolume: data.quoteVolume24H,
      high24h: data.high24H,
      low24h: data.low24H
    }
    console.log(data)
    console.log(`Exchange - ${selectedExchange.label}`)
    return tickerData
  }

  return (
      <>
        <div className="TradePage">
          <Header></Header>
          <div className="body">
            <div className="middle-section">
              <ExchangeSymbolSelectorTicker
                  exchanges={exchanges}
                  selectedExchange={selectedExchange}
                  onExchangeChange={handleExchangeChange}
                  currencyPair="ETHUSDT"
                  tickerData={tickerData}
              ></ExchangeSymbolSelectorTicker>
              <div className="tradingviewchart-container">
                <TradingViewAdvancedChart
                    selectedExchange={selectedExchange}
                    selectedSymbol={selectedSymbol.replace("_", "").replace("-", "").toUpperCase()}
                ></TradingViewAdvancedChart>
              </div>
              <OrderTradeHistory></OrderTradeHistory>
            </div>
            <div className="right-section">
              <div className="container-order-book-market-trade">
                <div className="order-book">
                  <OrderBook orderBookdata={orderBookData}></OrderBook>
                </div>
                <div className="market-trade">
                  <MarketTrades marketTradeDataArray={marketTradesDataArray}></MarketTrades>
                </div>
              </div>
              <div className="container-market-manual-trade">
                <div className="manual-trade">
                  <ManualTrade></ManualTrade>
                </div>
              </div>
            </div>
          </div>
        </div>
      </>
  );
};

export default TradePage;