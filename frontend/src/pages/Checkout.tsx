import React, { useState, useEffect } from 'react';
import axios from 'axios';

interface CartItem {
  id: number;
  name: string;
  price: number;
  cartQuantity: number;
}

interface OrderItem {
  productId: number;
  quantity: number;
  price: number;
}

const Checkout: React.FC = () => {
  const [cart, setCart] = useState<CartItem[]>([]);
  const [customerId, setCustomerId] = useState<string>('customer-' + Math.random().toString(36).substr(2, 9));
  const [paymentMethod, setPaymentMethod] = useState<string>('CREDIT_CARD');
  const [status, setStatus] = useState<string>('');
  const [error, setError] = useState<string>('');
  const [loading, setLoading] = useState<boolean>(false);
  const [sagaStatus, setSagaStatus] = useState<any>(null);

  useEffect(() => {
    loadCart();
  }, []);

  const loadCart = () => {
    const savedCart = JSON.parse(localStorage.getItem('cart') || '[]');
    setCart(savedCart);
  };

  const handleCheckout = async () => {
    if (cart.length === 0) {
      setError('Cart is empty');
      return;
    }

    setLoading(true);
    setError('');
    setStatus('Processing...');
    setSagaStatus(null);

    try {
      const total = cart.reduce((sum, item) => sum + item.price * item.cartQuantity, 0);
      const items: OrderItem[] = cart.map(item => ({
        productId: item.id,
        quantity: item.cartQuantity,
        price: item.price
      }));

      // Step 1: Create Order
      const orderResponse = await axios.post('http://localhost:8080/api/orders', {
        customerId,
        totalPrice: total,
        items,
        status: 'PENDING'
      });

      const orderId = orderResponse.data.id;
      setStatus('Order created. Processing payment...');

      // Step 2: Execute Saga Transaction
      const sagaResponse = await axios.post(
        `http://localhost:8080/api/orchestrator/saga/execute?orderId=${orderId}&amount=${total}&paymentMethod=${paymentMethod}`
      );

      setSagaStatus(sagaResponse.data);
      setStatus('');

      if (sagaResponse.data.status === 'COMPLETED') {
        setStatus('✓ Order placed successfully! Payment confirmed.');
        localStorage.removeItem('cart');
        setCart([]);
      } else if (sagaResponse.data.status === 'COMPENSATED' || sagaResponse.data.status === 'FAILED') {
        setError(`Order failed: ${sagaResponse.data.failureReason || 'Unknown error'}`);
      }
    } catch (err: any) {
      setError(
        err.response?.data?.message ||
        'Checkout failed. Make sure all services are running (API Gateway on 8080, Order Service on 8082, Payment Service on 8083, Orchestrator on 8084).'
      );
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  const total = cart.reduce((sum, item) => sum + item.price * item.cartQuantity, 0);

  return (
    <div style={{ padding: '20px', maxWidth: '600px', margin: '0 auto' }}>
      <h2>Checkout</h2>

      {cart.length === 0 ? (
        <p>Your cart is empty. Add some products before checkout.</p>
      ) : (
        <>
          <div style={{ backgroundColor: '#f5f5f5', padding: '15px', borderRadius: '8px', marginBottom: '20px' }}>
            <h3>Order Summary</h3>
            {cart.map(item => (
              <div key={item.id} style={{ display: 'flex', justifyContent: 'space-between', padding: '5px 0' }}>
                <span>{item.name} x {item.cartQuantity}</span>
                <span>${(item.price * item.cartQuantity).toFixed(2)}</span>
              </div>
            ))}
            <hr />
            <div style={{ display: 'flex', justifyContent: 'space-between', fontWeight: 'bold', fontSize: '18px' }}>
              <span>Total:</span>
              <span>${total.toFixed(2)}</span>
            </div>
          </div>

          <div style={{ marginBottom: '20px' }}>
            <div style={{ marginBottom: '15px' }}>
              <label style={{ display: 'block', marginBottom: '5px' }}>Customer ID:</label>
              <input
                type="text"
                value={customerId}
                onChange={(e) => setCustomerId(e.target.value)}
                style={{
                  width: '100%',
                  padding: '8px',
                  borderRadius: '4px',
                  border: '1px solid #ccc',
                  boxSizing: 'border-box'
                }}
              />
            </div>

            <div style={{ marginBottom: '15px' }}>
              <label style={{ display: 'block', marginBottom: '5px' }}>Payment Method:</label>
              <select
                value={paymentMethod}
                onChange={(e) => setPaymentMethod(e.target.value)}
                style={{
                  width: '100%',
                  padding: '8px',
                  borderRadius: '4px',
                  border: '1px solid #ccc',
                  boxSizing: 'border-box'
                }}
              >
                <option value="CREDIT_CARD">Credit Card</option>
                <option value="DEBIT_CARD">Debit Card</option>
                <option value="PAYPAL">PayPal</option>
                <option value="BANK_TRANSFER">Bank Transfer</option>
              </select>
            </div>
          </div>

          <button
            onClick={handleCheckout}
            disabled={loading}
            style={{
              width: '100%',
              padding: '12px',
              backgroundColor: loading ? '#ccc' : '#007bff',
              color: 'white',
              border: 'none',
              borderRadius: '4px',
              fontSize: '16px',
              fontWeight: 'bold',
              cursor: loading ? 'not-allowed' : 'pointer'
            }}
          >
            {loading ? 'Processing...' : 'Place Order'}
          </button>

          {status && (
            <div style={{
              marginTop: '20px',
              padding: '15px',
              backgroundColor: '#d4edda',
              color: '#155724',
              borderRadius: '4px',
              border: '1px solid #c3e6cb'
            }}>
              {status}
            </div>
          )}

          {error && (
            <div style={{
              marginTop: '20px',
              padding: '15px',
              backgroundColor: '#f8d7da',
              color: '#721c24',
              borderRadius: '4px',
              border: '1px solid #f5c6cb'
            }}>
              <strong>Error:</strong> {error}
            </div>
          )}

          {sagaStatus && (
            <div style={{
              marginTop: '20px',
              padding: '15px',
              backgroundColor: '#e7f3ff',
              color: '#004085',
              borderRadius: '4px',
              border: '1px solid #b3d9ff'
            }}>
              <h4>Transaction Status: {sagaStatus.status}</h4>
              <p><strong>Order ID:</strong> {sagaStatus.orderId}</p>
              {sagaStatus.paymentId && <p><strong>Payment ID:</strong> {sagaStatus.paymentId}</p>}
              {sagaStatus.failureReason && <p><strong>Reason:</strong> {sagaStatus.failureReason}</p>}
            </div>
          )}
        </>
      )}
    </div>
  );
};

export default Checkout;

