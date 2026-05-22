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
            gridTemplateColumns: 'repeat(auto-fill, minmax(300px, 1fr))',
            gap: '1rem'
          }}>
            {filteredProducts.map((product) => (
              <div key={product.id} style={{ border: '1px solid #e5e7eb', borderRadius: '8px', padding: '1rem' }}>
                <h3>{product.name}</h3>
                <p>{product.type}</p>
                {/* Prix changé de € à DT */}
                <p style={{ color: '#ec4899', fontWeight: 'bold' }}>{product.price} DT</p>
                <p>Stock: {product.stock}</p>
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