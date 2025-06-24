import React, { useState, useEffect } from "react";
import "./SymbolSelector.scss";
import axios from "axios";

interface Token {
  label: string;
  value: string;
}

interface SymbolSelectorProps {
  onSymbolChange: (symbol: string) => void;
}

const SymbolSelector: React.FC<SymbolSelectorProps> = ({ onSymbolChange }) => {
  const [tokens, setTokens] = useState<Token[]>([]);
  const [search, setSearch] = useState<string>("");
  const [displayTokens, setDisplayTokens] = useState<Token[]>([]);

  // Default tokens
  const defaultTokens: Token[] = [
    { label: "BTCUSDT", value: "BTC_USDT" },
    { label: "ETHUSDT", value: "ETH_USDT" },
    { label: "DOTUSDT", value: "DOT_USDT" },
    { label: "DOGEUSDT", value: "DOGE_USDT" },
    { label: "1INCHUSDT", value: "1INCH_USDT" },
    { label: "BNBUSDT", value: "BNB_USDT" },
    { label: "ADAUSDT", value: "ADA_USDT" },
    { label: "SOLUSDT", value: "SOL_USDT" },
    // ... add more tokens as needed
  ];

  //todo: (major) -> need to fetch symbols based on exchange. FE BE both will be updated

  // Fetch tokens from API
  const fetchTokens = async () => {
    try {
      const response = await axios.get(
        "https://localhost:8081/binance/public/marketdata/symbol-list"
      );
      const apiTokens = response.data.map((token: string) => ({
        label: token,
        value: token,
      }));
      // console.log(apiTokens)
      return apiTokens;
    } catch (error) {
      console.error("Failed to fetch tokens", error);   
      return defaultTokens; // Return default tokens in case of error
    }
  };

  useEffect(() => {
    fetchTokens().then((data) => {
      setTokens(data);
    });
  }, []);

  useEffect(() => {
    if (search === "") {
      setDisplayTokens(defaultTokens);
    } else {
      setDisplayTokens(tokens.filter((token) => token.label.includes(search.toUpperCase())));
    }
  }, [search, tokens]);

  const handleSymbolSelect = (symbol: Token) => {
    onSymbolChange(symbol.value);
  };

  return (
    <div className="SymbolSelector">
      <div className="label">Symbol</div>
      <input
        type="text"
        placeholder="Search Tokens"
        value={search}
        onChange={(e) => setSearch(e.target.value)}
      />
      <ul>
        {displayTokens.map((token) => (
          <li key={token.value} onClick={() => handleSymbolSelect(token)}>
            {token.label}
          </li>
        ))}
      </ul>
    </div>
  );
};

export default SymbolSelector;