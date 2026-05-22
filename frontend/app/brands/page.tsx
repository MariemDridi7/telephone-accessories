'use client';

import { useEffect, useState } from 'react';
import {
  getBrands,
  createBrand,
  updateBrand,
  deleteBrand,
  Brand
} from '@/lib/api';

const emptyForm = {
  name: '',
  country: '',
  logoUrl: ''
};

export default function BrandsPage() {
  const [brands, setBrands] = useState<Brand[]>([]);
  const [loading, setLoading] = useState(true);
  const [showModal, setShowModal] = useState(false);
  const [editing, setEditing] = useState<Brand | null>(null);
  const [form, setForm] = useState(emptyForm);

  useEffect(() => {
    loadData();
  }, []);

  const loadData = async () => {
    try {
      setLoading(true);
      const res = await getBrands();
      setBrands(res.data);
    } finally {
      setLoading(false);
    }
  };

  const openCreateModal = () => {
    setEditing(null);
    setForm(emptyForm);
    setShowModal(true);
  };

  const openEditModal = (item: Brand) => {
    setEditing(item);
    setForm({
      name: item.name,
      country: item.country,
      logoUrl: item.logoUrl || ''
    });
    setShowModal(true);
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    const payload: Omit<Brand, 'id'> = { name: form.name, country: form.country, logoUrl: form.logoUrl };

    if (editing) {
      await updateBrand(editing.id!, payload as Brand);
    } else {
      await createBrand(payload as Brand);
    }

    setShowModal(false);
    setForm(emptyForm);
    loadData();
  };

  const handleDelete = async (id: number) => {
    if (confirm('Confirmer la suppression ?')) {
      await deleteBrand(id);
      loadData();
    }
  };

  if (loading) return <div className="h-screen flex items-center justify-center">Chargement...</div>;

  return (
    <div className="min-h-screen bg-gray-50 p-8">
      <div className="max-w-4xl mx-auto">
<header className="bg-gradient-to-r from-purple-500 to-violet-600 text-white p-6 rounded-b-2xl shadow-lg mb-8">
          <div className="max-w-4xl mx-auto">
            <h1 className="text-3xl font-bold mb-2">Marques</h1>
            <p className="opacity-90">Gérez vos partenaires marques</p>
          </div>
        </header>

        <div className="bg-white rounded-xl shadow-sm overflow-hidden">
          <table className="w-full">
            <thead className="bg-gray-50">
              <tr>
                <th className="p-4 text-left font-semibold">Nom</th>
                <th className="p-4 text-left font-semibold">Pays</th>
                <th className="p-4 text-left font-semibold">Logo</th>
                <th className="p-4 w-24"></th>
              </tr>
            </thead>
            <tbody>
              {brands.map((brand) => (
                <tr key={brand.id} className="border-t hover:bg-gray-50">
                  <td className="p-4 font-medium">{brand.name}</td>
                  <td className="p-4">{brand.country}</td>
                  <td className="p-4">
                    {brand.logoUrl ? (
                      <img src={brand.logoUrl} alt="" className="h-8 w-8 rounded object-cover" />
                    ) : (
                      '—'
                    )}
                  </td>
                  <td className="p-4 flex space-x-2">
                    <button onClick={() => openEditModal(brand)} className="text-blue-600 hover:text-blue-800">✏️</button>
                    <button onClick={() => handleDelete(brand.id!)} className="text-red-600 hover:text-red-800">🗑️</button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>

        {showModal && (
          <div className="fixed inset-0 bg-black/50 flex items-center justify-center p-4">
            <div className="bg-white rounded-xl p-6 w-full max-w-md">
              <h2 className="text-xl font-bold mb-6">
                {editing ? 'Modifier' : 'Ajouter'} Marque
              </h2>
              <form onSubmit={handleSubmit} className="space-y-4">
                <input
                  className="w-full border rounded-lg p-3 focus:ring-2 focus:ring-purple-500"
                  placeholder="Nom de la marque"
                  value={form.name}
                  onChange={(e) => setForm({ ...form, name: e.target.value })}
                  required
                />
                <input
                  className="w-full border rounded-lg p-3 focus:ring-2 focus:ring-purple-500"
                  placeholder="Pays d'origine"
                  value={form.country}
                  onChange={(e) => setForm({ ...form, country: e.target.value })}
                  required
                />
                <input
                  className="w-full border rounded-lg p-3 focus:ring-2 focus:ring-purple-500"
                  placeholder="URL Logo (optionnel)"
                  value={form.logoUrl}
                  onChange={(e) => setForm({ ...form, logoUrl: e.target.value })}
                />
                <div className="flex gap-3 pt-2">
                  <button
                    type="button"
                    onClick={() => setShowModal(false)}
                    className="flex-1 border rounded-lg py-2 hover:bg-gray-50"
                  >
                    Annuler
                  </button>
                  <button
                    type="submit"
                    className="flex-1 bg-purple-600 text-white rounded-lg py-2 hover:bg-purple-700"
                  >
                    Enregistrer
                  </button>
                </div>
              </form>
            </div>
          </div>
        )}
      </div>
    </div>
  );
}
