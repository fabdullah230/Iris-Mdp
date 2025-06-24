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

  // This function generates suitable tickername for TradingViewCharts
  const generateTradingViewLabel = () => {
    const symbol = `${selectedExchange.value.toUpperCase()}:${selectedSymbol.toUpperCase()}`;
    setTradingViewExchangeLabel(symbol);
  };

  // Upon updated exchange, trigger generateTradingViewLabel() which updates the trading view
  useEffect(() => {
    generateTradingViewLabel();
  }, [selectedExchange, selectedSymbol]);

  // Upon updated state of tradingViewExchangeLabel, update the TradingView Chart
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

    // Cleanup function to remove the TradingView widget when the component unmounts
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
        height: '100%',
        symbol: tradingViewExchangeLabel,
        interval: 'H',
        timezone: 'exchange',
        theme: 'dark',
        style: '1',
        toolbar_bg: '#f1f3f6',
        withdateranges: true,
        hide_side_toolbar: false,
        allow_symbol_change: false,
        save_image: false,
        show_popup_button: true,
        locale: 'en'
      });
    }
  };

  return (
    <>
        <div id='technical-analysis-chart-demo' ref={widgetContainerRef}/>
    </>
  );
};

export default TradingViewAdvancedChart;