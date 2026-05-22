import axios from 'axios';

const API_BASE_URL = 'http://localhost:8888/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Types
export interface Accessory {
  id?: number;
  name: string;
  price: number;
  type: string;
  stock: number;
  description?: string;
  imageUrl?: string;
  category?: { id: number; name: string };
  brand?: { id: number; name: string };
}

export interface Category {
  id: number;
  name: string;
  description: string;
}

export interface Brand {
  id: number;
  name: string;
  country: string;
  logoUrl?: string;
}

// ========== ACCESSORIES API ==========
export const getAccessories = () => api.get<Accessory[]>('/accessories');
export const getAccessory = (id: number) => api.get<Accessory>(`/accessories/${id}`);
export const createAccessory = (data: Accessory) => api.post<Accessory>('/accessories', data);
export const updateAccessory = (id: number, data: Accessory) => api.put<Accessory>(`/accessories/${id}`, data);
export const deleteAccessory = (id: number) => api.delete(`/accessories/${id}`);
export const searchAccessories = (keyword: string) => api.get<Accessory[]>(`/accessories/search?keyword=${keyword}`);
export const getAccessoriesByBrand = (brandId: number) => api.get<Accessory[]>(`/accessories/brand/${brandId}`);
export const getAccessoriesByCategory = (categoryId: number) => api.get<Accessory[]>(`/accessories/category/${categoryId}`);

// ========== CATEGORIES API ==========
export const getCategories = () => api.get<Category[]>('/categories');
export const getCategory = (id: number) => api.get<Category>(`/categories/${id}`);
export const createCategory = (data: Category) => api.post<Category>('/categories', data);
export const updateCategory = (id: number, data: Category) => api.put<Category>(`/categories/${id}`, data);
export const deleteCategory = (id: number) => api.delete(`/categories/${id}`);

// ========== BRANDS API ==========
export const getBrands = () => api.get<Brand[]>('/brands');
export const getBrand = (id: number) => api.get<Brand>(`/brands/${id}`);
export const createBrand = (data: Brand) => api.post<Brand>('/brands', data);
export const updateBrand = (id: number, data: Brand) => api.put<Brand>(`/brands/${id}`, data);
export const deleteBrand = (id: number) => api.delete(`/brands/${id}`);