import React, { useEffect, useState } from 'react';
import axios from 'axios';

interface Product {
  id: number;
  name: string;
  price: number;
  description: string;
  quantity: number;
}

interface CartItem extends Product {
  cartQuantity: number;
}

const ProductList: React.FC = () => {
  const [products, setProducts] = useState<Product[]>([]);
  const [error, setError] = useState<string>('');
  const [loading, setLoading] = useState<boolean>(true);

  useEffect(() => {
    fetchProducts();
  }, []);

  const fetchProducts = async () => {
    try {
      setLoading(true);
      const response = await axios.get('http://localhost:8080/api/products');
      setProducts(response.data);
      setError('');
    } catch (err) {
      setError('Failed to fetch products. Make sure API Gateway is running on port 8080.');
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  const addToCart = (product: Product) => {
    const cart = JSON.parse(localStorage.getItem('cart') || '[]');
    const existingItem = cart.find((item: CartItem) => item.id === product.id);

    if (existingItem) {
      existingItem.cartQuantity += 1;
    } else {
      cart.push({ ...product, cartQuantity: 1 });
    }

    localStorage.setItem('cart', JSON.stringify(cart));
    alert(`${product.name} added to cart!`);
  };

  if (loading) return <div><h2>Loading products...</h2></div>;
  if (error) return <div style={{ color: 'red', padding: '20px' }}><h2>Error</h2><p>{error}</p></div>;

  return (
    <div style={{ padding: '20px' }}>
      <h2>Product Listing</h2>
      {products.length === 0 ? (
        <p>No products available</p>
      ) : (
        <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fill, minmax(300px, 1fr))', gap: '20px' }}>
          {products.map(product => (
            <div key={product.id} style={{ border: '1px solid #ccc', padding: '15px', borderRadius: '8px' }}>
              <h3>{product.name}</h3>
              <p>{product.description}</p>
              <p><strong>Price:</strong> ${product.price.toFixed(2)}</p>
              <p><strong>Available:</strong> {product.quantity} units</p>
              <button
                onClick={() => addToCart(product)}
                disabled={product.quantity === 0}
                style={{
                  padding: '10px 20px',
                  backgroundColor: product.quantity === 0 ? '#ccc' : '#007bff',
                  color: 'white',
                  border: 'none',
                  borderRadius: '4px',
                  cursor: product.quantity === 0 ? 'not-allowed' : 'pointer'
                }}
              >
                {product.quantity === 0 ? 'Out of Stock' : 'Add to Cart'}
              </button>
            </div>
          ))}
        </div>
      )}
    </div>
  );
};

export default ProductList;

