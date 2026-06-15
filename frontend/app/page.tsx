'use client';

import { useState, useEffect } from 'react';

interface Accessory {
  id: number;
  name: string;
  price: number;
  type: string;
  stock: number;
}

export default function Home() {
  const [products, setProducts] = useState<Accessory[]>([]);
  const [loading, setLoading] = useState(true);
  const [search, setSearch] = useState('');

  useEffect(() => {
    fetch('http://localhost:8888/api/accessories')
      .then(res => res.json())
      .then(data => {
        setProducts(data);
        setLoading(false);
      })
      .catch(error => {
        console.error('Erreur:', error);
        setLoading(false);
      });
  }, []);

  const filteredProducts = products.filter(p =>
    p.name.toLowerCase().includes(search.toLowerCase())
  );

  return (
    <div>
      {/* Header - Couleur changée en rose */}
      <header style={{ backgroundColor: '#ec4899', color: 'white', padding: '1rem' }}>
        <h1>📱 Phone Accessories</h1>
      </header>

      <main style={{ maxWidth: '1200px', margin: '0 auto', padding: '2rem' }}>
        <h1 style={{ fontSize: '2rem', marginBottom: '1rem' }}>Nos Accessoires</h1>
        
        <input
          type="text"
          placeholder="Rechercher un produit..."
          value={search}
          onChange={(e) => setSearch(e.target.value)}
          style={{
            width: '100%',
            padding: '0.75rem',
            marginBottom: '2rem',
            border: '1px solid #ccc',
            borderRadius: '8px',
            fontSize: '1rem'
          }}
        />
        
{loading ? (
  <p>Chargement...</p>
) : filteredProducts.length === 0 ? (
  <p>Aucun produit trouvé</p>
) : (
  <div style={{
    display: 'grid',
    gridTemplateColumns: 'repeat(auto-fill, minmax(280px, 1fr))',
    gap: '1.5rem'
  }}>
    {filteredProducts.map((product) => (
      <div key={product.id} style={{ 
        border: '1px solid #e5e7eb', 
        borderRadius: '12px', 
        padding: '1rem',
        transition: 'transform 0.2s, box-shadow 0.2s',
        cursor: 'pointer',
        backgroundColor: 'white'
      }}
      onMouseEnter={(e) => {
        e.currentTarget.style.transform = 'translateY(-4px)';
        e.currentTarget.style.boxShadow = '0 10px 25px -5px rgba(0,0,0,0.1)';
      }}
      onMouseLeave={(e) => {
        e.currentTarget.style.transform = 'translateY(0)';
        e.currentTarget.style.boxShadow = 'none';
      }}>
        
        {/* Image */}
        {product.imageUrl ? (
          <img 
            src={product.imageUrl} 
            alt={product.name}
            style={{ 
              width: '100%', 
              height: '180px', 
              objectFit: 'contain',
              marginBottom: '1rem',
              borderRadius: '8px',
              backgroundColor: '#f9fafb'
            }}
          />
        ) : (
          <div style={{ 
            width: '100%', 
            height: '180px', 
            backgroundColor: '#f3f4f6',
            display: 'flex',
            alignItems: 'center',
            justifyContent: 'center',
            marginBottom: '1rem',
            borderRadius: '8px',
            fontSize: '2rem'
          }}>
            📱
          </div>
        )}
        
        {/* Info produit */}
        <h3 style={{ fontSize: '1rem', fontWeight: '600', marginBottom: '0.5rem' }}>{product.name}</h3>
        <p style={{ color: '#6b7280', fontSize: '0.85rem', marginBottom: '0.5rem' }}>{product.type}</p>
        <p style={{ color: '#ec4899', fontWeight: 'bold', fontSize: '1.2rem' }}>{product.price} DT</p>
        <p style={{ 
          fontSize: '0.8rem', 
          color: product.stock > 10 ? '#10b981' : (product.stock > 0 ? '#f59e0b' : '#ef4444'),
          marginTop: '0.5rem'
        }}>
          {product.stock > 0 ? `📦 Stock: ${product.stock}` : '❌ Rupture de stock'}
        </p>
      </div>
    ))}
  </div>
)}
      </main>

      <footer style={{ backgroundColor: '#1f2937', color: 'white', padding: '1rem', textAlign: 'center', marginTop: '2rem' }}>
        <p>&copy; 2026 Phone Accessories</p>
      </footer>
    </div>
  );
}