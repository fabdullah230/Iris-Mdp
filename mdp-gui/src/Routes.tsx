import React from 'react';
import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom';
import TradePage from './pages/TradePage/TradePage';

const AppRoutes: React.FC = () => {
  return (
    <Router>
        <Routes >
            {/* Default redirect to /trade */}
            <Route path="/" element={<Navigate to="/trade" />} />
            <Route path="/trade" element={<TradePage />}/>
        </Routes>
    </Router>
  );
};

export default AppRoutes;