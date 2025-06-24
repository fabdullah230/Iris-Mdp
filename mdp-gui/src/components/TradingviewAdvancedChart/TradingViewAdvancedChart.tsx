import React, { useEffect, useState, useRef } from 'react';

interface Exchange {
  label: string;
  value: string;
}

interface ExchangeSelectorProps {
  selectedExchange: Exchange;
  selectedSymbol: string;
}

let tradingViewWidget: any = null;
let tvScriptLoadingPromise: Promise<void> | null = null;

const TradingViewAdvancedChart: React.FC<ExchangeSelectorProps> = ({
                                                                     selectedExchange,
                                                                     selectedSymbol
                                                                   }) => {
  const widgetContainerRef = useRef<HTMLDivElement>(null);
  const [tradingViewExchangeLabel, setTradingViewExchangeLabel] = useState('GATEIO:ETHUSDT');

  const generateTradingViewLabel = () => {
    const symbol = `${selectedExchange.value.toUpperCase()}:${selectedSymbol.toUpperCase()}`;
    setTradingViewExchangeLabel(symbol);
  };

  useEffect(() => {
    generateTradingViewLabel();
  }, [selectedExchange, selectedSymbol]);

  useEffect(() => {
    if (!tvScriptLoadingPromise) {
      tvScriptLoadingPromise = new Promise((resolve) => {
        const script = document.createElement('script');
        script.src = 'https://s3.tradingview.com/tv.js';
        script.async = true;
        script.onload = () => resolve();
        document.body.appendChild(script);
      });
    }
    tvScriptLoadingPromise.then(createWidget);

    return () => {
      if (tradingViewWidget) {
        tradingViewWidget.remove();
        tradingViewWidget = null;
      }
    };
  }, [tradingViewExchangeLabel]);

  const createWidget = () => {
    if (widgetContainerRef.current && 'TradingView' in window) {
      tradingViewWidget = new (window as any).TradingView.widget({
        container_id: widgetContainerRef.current.id,
        width: '100%',
        height: '100%', // Changed from 50% to 100%
        symbol: tradingViewExchangeLabel,
        interval: '15', // Changed from 'H' to '15' for 15-minute default
        timezone: 'exchange',
        theme: 'dark',
        style: '1',
        toolbar_bg: '#1e2329',
        withdateranges: true,
        hide_side_toolbar: false,
        allow_symbol_change: false,
        save_image: false,
        show_popup_button: false, // Changed to false for cleaner look
        locale: 'en',
        // Additional settings for better appearance
        enable_publishing: false,
        hide_top_toolbar: false,
        hide_legend: false,
        watchlist: false,
        details: false,
        hotlist: false,
        calendar: false
      });
    }
  };

  return (
      <div
          id='technical-analysis-chart-demo'
          ref={widgetContainerRef}
          style={{ width: '100%', height: '100%' }}
      />
  );
};

export default TradingViewAdvancedChart;