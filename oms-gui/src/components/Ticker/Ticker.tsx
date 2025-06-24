import './Ticker.scss';

interface Exchange {
  label: string;
  value: string;
}

interface TickerData {
  last: number;
  lowestAsk: number;
  highestBid: number;
  changePercentage: number;
  baseVolume: number;
  quoteVolume: number;
  high24h: number;
  low24h: number;
  selectedExchange: string;
  currencyPair: string
}

interface TickerProps {
  tickerData: TickerData
}

const Ticker: React.FunctionComponent<TickerProps> = ({tickerData}) => {
  const isPositiveChange = tickerData.changePercentage > 0;

  // Format numerical tickerData to 2 decimal places
  const fomrmattedChangePercentage = tickerData.changePercentage.toFixed(2);
  const formattedLast = tickerData.last.toLocaleString(undefined, { minimumFractionDigits: 2, maximumFractionDigits: 2 });
  const formattedHigh24h = tickerData.high24h.toLocaleString(undefined, { minimumFractionDigits: 2, maximumFractionDigits: 2 });
  const formattedLow24h = tickerData.low24h.toLocaleString(undefined, { minimumFractionDigits: 2, maximumFractionDigits: 2 });
  const formattedBaseVolume = tickerData.baseVolume.toLocaleString(undefined, { minimumFractionDigits: 2, maximumFractionDigits: 2 });
  const formattedQuoteVolume = tickerData.quoteVolume.toLocaleString(undefined, { minimumFractionDigits: 2, maximumFractionDigits: 2 });

  return (
    <div className="Ticker">
      <div className="container-symbol">
        <div className="symbol">{tickerData.currencyPair}</div>
        <div className="container-exchange-trade">
          <div className="exchange-trade">SPOT | {tickerData.selectedExchange}</div>
        </div>
      </div>
      <div className="container-last-price">
        <div className={`last-price-bg ${isPositiveChange ? 'positive' : 'negative'}`}>{formattedLast}</div>
        <div className="last-price">${formattedLast}</div>
      </div>
      <div className="container-change24">
        <span>24h Change </span>
        <div className={`change24 ${isPositiveChange ? 'positive' : 'negative'}`}>{fomrmattedChangePercentage}%</div>
      </div>
      <div className="container-high24">
        <span>24h High</span>
        <div className="high24">{formattedHigh24h}</div>
      </div>
      <div className="container-low24">
        <span>24h Low</span>
        <div className="low24">{formattedLow24h}</div>
      </div>
      <div className="container-volume24">
        <span>24h Volume (Base)</span>
        <div className="volume24">{formattedBaseVolume}</div>
      </div>
      <div className="container-volume24">
        <span>24h Volume (Quote)</span>
        <div className="volume24">{formattedQuoteVolume}</div>
      </div>
    </div>
  );
};

export default Ticker;