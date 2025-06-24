import React from 'react';
import { render, unmountComponentAtNode } from 'react-dom';
import { act } from 'react-dom/test-utils';
import TradingViewAdvancedChart from './TradingViewAdvancedChart';

// Mock the TradingView library
window.TradingView = {
  widget: jest.fn()
};

describe('TradingViewAdvancedChart', () => {
  let container = null;

  beforeEach(() => {
    // Set up a DOM element as a render target
    container = document.createElement('div');
    document.body.appendChild(container);
  });

  afterEach(() => {
    unmountComponentAtNode(container);
    container.remove();
    container = null;
  });

  it('renders without crashing', () => {
    act(() => {
      render(<TradingViewAdvancedChart selectedExchange={{ label: 'Exchange', value: 'exchange' }} />, container);
    });
    expect(container).toBeDefined();
  });

  it('updates the TradingView widget when selectedExchange changes', () => {
    act(() => {
      render(<TradingViewAdvancedChart selectedExchange={{ label: 'Exchange', value: 'exchange' }} />, container);
    });

    act(() => {
      render(<TradingViewAdvancedChart selectedExchange={{ label: 'New Exchange', value: 'new-exchange' }} />, container);
    });

    expect(window.TradingView.widget).toHaveBeenCalledTimes(2);
    expect(window.TradingView.widget).toHaveBeenNthCalledWith(
      1,
      expect.objectContaining({ symbol: 'exchange:ETHUSDT' })
    );
    expect(window.TradingView.widget).toHaveBeenNthCalledWith(
      2,
      expect.objectContaining({ symbol: 'new-exchange:ETHUSDT' })
    );
  });
});