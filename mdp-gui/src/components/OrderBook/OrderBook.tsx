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

  // Extract the latest bids and asks arrays from the data
  const latestBids = orderBookdata?.bids || [];
  const latestAsks = orderBookdata?.asks || [];

  return (
    <>
      <div className="OrderBook">
        <div className="container-title">
          <div className="title">Order Book</div>
        </div>
        <div className="container-table">
          <table className="table-bid">
            <thead>
              <tr>
                <th>Price</th>
                <th className="trade-amount fixed-width">Amount</th>
                <th className="trade-total fixed-width">Total</th>
              </tr>
            </thead>
            <tbody>
              {latestBids.map((bid, index) => {
                const {price, amount} = bid;
                const rowClass = 'green';
                const total = price * amount;

                return (
                  <tr key={index}>
                    <td className={rowClass}>
                      {price.toLocaleString(undefined, {
                        minimumFractionDigits: 2,
                        maximumFractionDigits: 2,
                      })}
                    </td>
                    <td className="trade-amount fixed-width">{amount.toFixed(4)}</td>
                    <td className="trade-total ">{total.toFixed(4)}</td>
                  </tr>
                );
              })}
            </tbody>
          </table>
          <table className="table-ask">
            <thead>
              <tr>
                <th>Price</th>
                <th className="trade-amount fixed-width">Amount</th>
                <th className="trade-total fixed-width">Total</th>
              </tr>
            </thead>
            <tbody>
              {latestAsks.map((ask, index) => {
                const {price, amount} = ask;
                const rowClass = 'red';
                const total = price * amount;

                return (
                  <tr key={index}>
                    <td className={rowClass}>
                      {price.toLocaleString(undefined, {
                        minimumFractionDigits: 2,
                        maximumFractionDigits: 2,
                      })}
                    </td>
                    <td className="trade-amount">{amount.toFixed(4)}</td>
                    <td className="trade-total">{total.toFixed(4)}</td>
                  </tr>
                );
              })}
            </tbody>
          </table>
        </div>
      </div>
    </>
  );
};

export default OrderBook;