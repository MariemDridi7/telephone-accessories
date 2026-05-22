// app/components/ProductCard.tsx
interface ProductCardProps {
  id: number;
  name: string;
  price: number;
  type: string;
  stock: number;
  onAddToCart?: (id: number) => void;
}

export default function ProductCard({ id, name, price, type, stock, onAddToCart }: ProductCardProps) {
  return (
    <div className="product-card">
      <div className="product-info">
        <h3 className="product-title">{name}</h3>
        <p className="text-gray-600 text-sm mb-2">{type}</p>
        <div className="flex justify-between items-center mt-3">
          <span className="product-price">{price} €</span>
          <span className={`text-sm ${stock > 0 ? 'text-green-600' : 'text-red-600'}`}>
            {stock > 0 ? `Stock: ${stock}` : 'Rupture'}
          </span>
        </div>
        <button 
          onClick={() => onAddToCart?.(id)}
          className="btn btn-primary w-full mt-3"
          disabled={stock === 0}
        >
          Ajouter au panier
        </button>
      </div>
    </div>
  );
}