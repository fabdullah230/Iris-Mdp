import React from 'react';
import './MarketTrades.scss';
import { time } from 'console';

interface MarketTradesProps {
  marketTradeDataArray: MarketTradeData[]
}

interface MarketTradeData {
  id: number;
  timestamp: number;
  side: string;
  symbol: string;
  amount: number;
  price: number;
}


const MarketTrades: React.FC<MarketTradesProps> = ({marketTradeDataArray}) => {

  const formatTimestampToUTC = (timestamp: number) => {
    const date = new Date(timestamp);
    return date.toLocaleString('en-US', {
      hour12: false,
      hour: 'numeric',
      minute: 'numeric',
      second: 'numeric',
      timeZone: 'UTC',
    });
  };

  const latestTrades = [...marketTradeDataArray].reverse(); // Reverse the array

  return (
    <div className="MarketTrades">
      <div className="container-title">
        <div className="title">Market Trades</div>
      </div>
      <div className="container-table">
        <table>
          <thead>
            <tr>
              <th>Price</th>
              <th className="trade-amount">Amount</th>
              <th className="trade-time">Time</th>
            </tr>
          </thead>
          <tbody>
            {latestTrades.map((trade, index) => {
              const tradeTime = formatTimestampToUTC(trade.timestamp * 1000);
              const isBuy = trade.side === 'buy';
              const rowClass = isBuy ? 'green' : 'red';

              return (
                <tr key={trade.id}>
                  <td className={rowClass}>
                    {trade.price.toLocaleString(undefined, { minimumFractionDigits: 2, maximumFractionDigits: 2 })}
                  </td>
                  <td className="trade-amount">{trade.amount.toFixed(5)}</td>
                  <td className="trade-time">{tradeTime}</td>
                </tr>
              );
            })}
          </tbody>
        </table>
      </div>
    </div>
  );
};

export default MarketTrades;