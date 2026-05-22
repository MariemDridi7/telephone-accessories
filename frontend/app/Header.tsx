// app/components/Header.tsx
export default function Header() {
  return (
    <header className="bg-white shadow-md sticky top-0 z-50">
      <nav className="container mx-auto px-4 py-4 flex justify-between items-center">
        <div className="flex items-center gap-2">
          <h1 className="text-2xl font-bold text-blue-600">
            📱 Phone Accessories
          </h1>
        </div>
        
        <div className="flex gap-6 items-center">
          <a href="/" className="hover:text-blue-600 transition">Accueil</a>
          <a href="/products" className="hover:text-blue-600 transition">Produits</a>
          <a href="/about" className="hover:text-blue-600 transition">À propos</a>
          <button className="btn btn-primary">
            🛒 Panier (0)
          </button>
        </div>
      </nav>
    </header>
  );
}