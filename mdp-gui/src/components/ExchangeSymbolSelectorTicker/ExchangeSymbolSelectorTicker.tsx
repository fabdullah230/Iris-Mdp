import './ExchangeSymbolSelectorTicker.scss'
import arrowImage from '../../assets/icons/down-arrow-white.png'
import whiteCheckMark from '../../assets/icons/white-check-mark.png'
import React, { useState } from 'react';

interface Exchange {
    id: number;
    label: string;
    value: string;
    symbol: string;
    icon: string;
}

interface TickerData {
    last: number;
    changePercentage: number;
    baseVolume: number;
    quoteVolume: number;
    high24h: number;
    low24h: number;
}



interface ExchangeSymbolSelectorTickerProps {
    currencyPair: string
    exchanges: Exchange[];
    selectedExchange: Exchange;
    onExchangeChange: (exchange: Exchange) => void;
    tickerData: TickerData;
}
 
const ExchangeSymbolSelectorTicker: React.FunctionComponent<ExchangeSymbolSelectorTickerProps> = ({currencyPair, exchanges, selectedExchange, onExchangeChange,tickerData}) => {
    const [showCurrencyPairDropdown, setCurrencyPairDropdown] = useState(false);
    const [showTradeTypeDropdown, setTradeTypeDropdown] = useState(false);
    const [showExchangeDropdown, setShowExchangeDropdown] = useState(false);

    const handleExchangeSelectorHover = () => {
        setShowExchangeDropdown(true);
      };
    
    const handleExchangeSelectorLeave = () => {
        setShowExchangeDropdown(false);
    };

    const handleCurrencyPairHover = () => {
        setCurrencyPairDropdown(true);
      };
    
    const handleCurrencyPairLeave = () => {
        setCurrencyPairDropdown(false);
    };

    const handleTradeTypeHover = () => {
        setTradeTypeDropdown(true);
      };
    
    const handleTradeTypeLeave = () => {
        setTradeTypeDropdown(false);
    };

    const formattedCurrencyPair = currencyPair.replace("_", "")
    const isPositiveChange = tickerData.changePercentage > 0;
    // Format numerical data to 2 decimal places
    const formattedChangePercentage = tickerData.changePercentage.toFixed(2);
    const formattedLast = tickerData.last.toLocaleString(undefined, { minimumFractionDigits: 2, maximumFractionDigits: 2 });
    const formattedHigh24h = tickerData.high24h.toLocaleString(undefined, { minimumFractionDigits: 2, maximumFractionDigits: 2 });
    const formattedLow24h = tickerData.low24h.toLocaleString(undefined, { minimumFractionDigits: 2, maximumFractionDigits: 2 });
    const formattedBaseVolume = tickerData.baseVolume.toLocaleString(undefined, { minimumFractionDigits: 2, maximumFractionDigits: 2 });
    const formattedQuoteVolume = tickerData.quoteVolume.toLocaleString(undefined, { minimumFractionDigits: 2, maximumFractionDigits: 2 });

    return (
        <div className="ExchangeSymbolSelectorTicker">
            <div className='currency-pair-container'>
                <div className="currency-pair" onMouseEnter={handleCurrencyPairHover} onMouseLeave={handleCurrencyPairLeave}>
                    <div className="currency-pair-label">{formattedCurrencyPair}</div>
                    <div className={`arrow-img-container ${showCurrencyPairDropdown ? 'rotate' : ''}`}>
                        <img className="arrow-image" src={arrowImage} alt="Arrow"></img>
                    </div>
                    {showCurrencyPairDropdown && (
                    <div className="dropdown-content">
                        
                    </div>
                    )}
                </div>
            </div>
            <div className="trade-type-selector-container">
                <div className="trade-type" onMouseEnter={handleTradeTypeHover} onMouseLeave={handleTradeTypeLeave}>
                    <div className="trade-type-label">SPOT</div>
                    <div className={`arrow-img-container ${showTradeTypeDropdown ? 'rotate' : ''}`}>
                        <img className="arrow-image" src={arrowImage} alt="Arrow"></img>
                    </div>
                    {showTradeTypeDropdown && (
                    <div className="dropdown-content">
                        
                    </div>
                    )}
                </div>
            </div>
            <div className="exchange-selector-container">
                <div
                    className="exchange-selector"
                    onMouseEnter={handleExchangeSelectorHover}
                    onMouseLeave={handleExchangeSelectorLeave}>
                    <div className="exchange-label">{selectedExchange.label}</div>
                        <div className={`arrow-img-container ${showExchangeDropdown ? "rotate" : ""}`}>
                        <img className="arrow-image" src={arrowImage} alt="Arrow" />
                    </div>

                    {showExchangeDropdown && (
                    <div className="dropdown-content">
                        {exchanges.map((exchange) => (
                        <div
                            className={`exchange-option-container ${exchange === selectedExchange ? "selected" : ""}`}
                            onClick={() => onExchangeChange(exchange)}
                            key={exchange.id}
                        >
                            <img className="exchange-option-img" src={exchange.icon} alt="exchange-icon" />
                            <div className="exchange-option-label">{exchange.label}</div>
                            {exchange === selectedExchange && (
                            <img className="exchange-selection-icon" src={whiteCheckMark} alt="selection-icon" />
                            )}
                        </div>
                        ))}
                    </div>
                    )}
                </div>
            </div>

            <div className="ticker-container">
                <div className="container-last-price">
                    <div className={`last-price-bg ${isPositiveChange ? 'positive' : 'negative'}`}>{formattedLast}</div>
                    <div className="last-price">${formattedLast}</div>
                </div>
                <div className="container-change24">
                    <span>24h Change </span>
                    <div className={`change24 ${isPositiveChange ? 'positive' : 'negative'}`}>{formattedChangePercentage}%</div>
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

        </div>
     );
}
 
export default ExchangeSymbolSelectorTicker;