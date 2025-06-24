import './OrderBook.scss';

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

interface OrderBookProps {
  orderBookdata: OrderBookData
}

const OrderBook: React.FunctionComponent<OrderBookProps> = ({ orderBookdata }) => {
  const latestBids = orderBookdata?.bids || [];
  const latestAsks = orderBookdata?.asks || [];

  return (
      <div className="OrderBook">
        <div className="container-title">
          <h3 className="title">Order Book</h3>
        </div>
        <div className="orderbook-content">
          <div className="book-headers">
            <div className="bids-header">Bids</div>
            <div className="asks-header">Asks</div>
          </div>
          <div className="book-content">
            <div className="bids-container">
              <table>
                <thead>
                <tr>
                  <th>Price</th>
                  <th>Amount</th>
                  <th>Total</th>
                </tr>
                </thead>
                <tbody>
                {latestBids.map((bid, index) => (
                    <tr key={index}>
                      <td className="price">{bid.price.toFixed(2)}</td>
                      <td>{bid.amount.toFixed(4)}</td>
                      <td>{(bid.price * bid.amount).toFixed(2)}</td>
                    </tr>
                ))}
                </tbody>
              </table>
            </div>
            <div className="asks-container">
              <table>
                <thead>
                <tr>
                  <th>Price</th>
                  <th>Amount</th>
                  <th>Total</th>
                </tr>
                </thead>
                <tbody>
                {latestAsks.map((ask, index) => (
                    <tr key={index}>
                      <td className="price">{ask.price.toFixed(2)}</td>
                      <td>{ask.amount.toFixed(4)}</td>
                      <td>{(ask.price * ask.amount).toFixed(2)}</td>
                    </tr>
                ))}
                </tbody>
              </table>
            </div>
          </div>
        </div>
      </div>
  );
};
export default OrderBook;