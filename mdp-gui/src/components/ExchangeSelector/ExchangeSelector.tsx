import './ExchangeSelector.scss'
import NavButton from '../Buttons/NavButton';

interface Exchange {
    label: string;
    value: string;
    symbol: string;
}
  
interface ExchangeSelectorProps {
  exchanges: Exchange[];
  selectedExchange: Exchange;
  onExchangeChange: (exchange: Exchange) => void;
}

const ExchangeSelector: React.FC<ExchangeSelectorProps> = ({
  exchanges,
  selectedExchange,
  onExchangeChange
}) => {

  return (
    <div className="ExchangeSelector">

      <div className="label">Exchange</div>

      <select
        value={selectedExchange.value}
        onChange={e => {
          const selectedValue = e.target.value;
          const selectedExchange = exchanges.find(x => x.value === selectedValue);
          if (selectedExchange) {
            onExchangeChange(selectedExchange);
          }
        }}>

        <option disabled value="">Select Exchange</option>

        {exchanges.map(exchange => (
          <option key={exchange.value} value={exchange.value}>
            {exchange.label}
            {/* Assuming that each exchange has an associated icon */}
            {/* <img src={`/icon-${exchange.value}.svg`} alt={exchange.label} />   */}
          </option>
        ))}

      </select>

      <div className="nav-container">
        <NavButton backgroundcolor="#131722" textcolor="white" padding="8px 16px">Spot</NavButton>
        <NavButton backgroundcolor="#131722" textcolor="white" padding="8px 16px">Futures</NavButton>
      </div>

    </div>
  )
}


export default ExchangeSelector