import React from 'react';
import { BrowserRouter as Router, Routes, Route, Link } from 'react-router-dom';
import ProductList from './pages/ProductList.tsx';
import Cart from './pages/Cart.tsx';
import Checkout from './pages/Checkout.tsx';
import './App.css';

function App() {
  return (
    <Router>
      <div style={{ minHeight: '100vh', backgroundColor: '#f9f9f9' }}>
        <nav style={{
          backgroundColor: '#333',
          padding: '15px 20px',
          color: 'white',
          display: 'flex',
          gap: '20px',
          alignItems: 'center',
          boxShadow: '0 2px 4px rgba(0,0,0,0.1)'
        }}>
          <h1 style={{ margin: '0', fontSize: '24px', flex: 1 }}>Shopping Cart</h1>
          <Link to="/" style={{ color: 'white', textDecoration: 'none', padding: '8px 15px', borderRadius: '4px', backgroundColor: 'rgba(255,255,255,0.1)' }}>
            Products
          </Link>
          <Link to="/cart" style={{ color: 'white', textDecoration: 'none', padding: '8px 15px', borderRadius: '4px', backgroundColor: 'rgba(255,255,255,0.1)' }}>
            Cart
          </Link>
          <Link to="/checkout" style={{ color: 'white', textDecoration: 'none', padding: '8px 15px', borderRadius: '4px', backgroundColor: 'rgba(255,255,255,0.1)' }}>
            Checkout
          </Link>
        </nav>
        <div style={{ padding: '20px' }}>
          <Routes>
            <Route path="/" element={<ProductList />} />
            <Route path="/cart" element={<Cart />} />
            <Route path="/checkout" element={<Checkout />} />
          </Routes>
        </div>
      </div>
    </Router>
  );
}

export default App;
