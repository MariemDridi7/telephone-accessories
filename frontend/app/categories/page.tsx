'use client';

import { useEffect, useState } from 'react';
import {
  getCategories,
  createCategory,
  updateCategory,
  deleteCategory,
  Category
} from '@/lib/api';

const emptyForm = {
  name: '',
  description: ''
};

export default function CategoriesPage() {
  const [categories, setCategories] = useState<Category[]>([]);
  const [loading, setLoading] = useState(true);
  const [showModal, setShowModal] = useState(false);
  const [editing, setEditing] = useState<Category | null>(null);
  const [form, setForm] = useState(emptyForm);

  useEffect(() => {
    loadData();
  }, []);

  const loadData = async () => {
    try {
      setLoading(true);
      const res = await getCategories();
      setCategories(res.data);
    } finally {
      setLoading(false);
    }
  };

  const openCreateModal = () => {
    setEditing(null);
    setForm(emptyForm);
    setShowModal(true);
  };

  const openEditModal = (item: Category) => {
    setEditing(item);
    setForm({
      name: item.name,
      description: item.description
    });
    setShowModal(true);
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    const payload: Omit<Category, 'id'> = { name: form.name, description: form.description };

    if (editing) {
      await updateCategory(editing.id!, payload as Category);
    } else {
      await createCategory(payload as Category);
    }

    setShowModal(false);
    setForm(emptyForm);
    loadData();
  };

  const handleDelete = async (id: number) => {
    if (confirm('Confirmer la suppression ?')) {
      await deleteCategory(id);
      loadData();
    }
  };

  if (loading) return <div className="h-screen flex items-center justify-center">Chargement...</div>;

  return (
    <div className="min-h-screen bg-gray-50 p-8">
      <div className="max-w-4xl mx-auto">
<header className="bg-gradient-to-r from-green-500 to-emerald-600 text-white p-6 rounded-b-2xl shadow-lg mb-8">
          <div className="max-w-4xl mx-auto">
            <h1 className="text-3xl font-bold mb-2">Catégories</h1>
            <p className="opacity-90">Organisez vos catégories d'accessoires</p>
          </div>
        </header>

        <div className="bg-white rounded-xl shadow-sm overflow-hidden">
          <table className="w-full">
            <thead className="bg-gray-50">
              <tr>
                <th className="p-4 text-left font-semibold">Nom</th>
                <th className="p-4 text-left font-semibold">Description</th>
                <th className="p-4 w-24"></th>
              </tr>
            </thead>
            <tbody>
              {categories.map((category) => (
                <tr key={category.id} className="border-t hover:bg-gray-50">
                  <td className="p-4 font-medium">{category.name}</td>
                  <td className="p-4 text-gray-600">{category.description}</td>
                  <td className="p-4 flex space-x-2">
                    <button onClick={() => openEditModal(category)} className="text-blue-600 hover:text-blue-800">✏️</button>
                    <button onClick={() => handleDelete(category.id!)} className="text-red-600 hover:text-red-800">🗑️</button>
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
                {editing ? 'Modifier' : 'Ajouter'} Catégorie
              </h2>
              <form onSubmit={handleSubmit} className="space-y-4">
                <input
                  className="w-full border rounded-lg p-3 focus:ring-2 focus:ring-blue-500"
                  placeholder="Nom de la catégorie"
                  value={form.name}
                  onChange={(e) => setForm({ ...form, name: e.target.value })}
                  required
                />
                <textarea
                  className="w-full border rounded-lg p-3 focus:ring-2 focus:ring-blue-500 h-24"
                  placeholder="Description"
                  value={form.description}
                  onChange={(e) => setForm({ ...form, description: e.target.value })}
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
                    className="flex-1 bg-blue-600 text-white rounded-lg py-2 hover:bg-blue-700"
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
