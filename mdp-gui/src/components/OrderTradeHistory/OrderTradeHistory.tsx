import React from 'react';
import './OrderTradeHistory.scss';

interface OrderTradeHistoryProps {}

const OrderTradeHistory: React.FC<OrderTradeHistoryProps> = () => {
  return (
    <>
      <div className="OrderTradeHistory">
        <div className="container-table">
          <table className="table-bid">
            <thead>
              <tr>
                <th className="table-column-header selected">Open Orders (0)</th>
                <th className="table-column-header">Order History</th>
                <th className="table-column-header">Trade History</th>
                <th className="table-column-header">Funds</th>
              </tr>
            </thead>
            <tbody></tbody>
          </table>
        </div>
      <div className="body">
        <div className="text">
          <span className="login">Login</span> or <span className="sign-up">Sign Up</span> to access
        </div>
      </div>
    </div>
    </>
  );
};

export default OrderTradeHistory;