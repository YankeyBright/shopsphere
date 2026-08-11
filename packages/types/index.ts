

export interface Product {
    id: string;
  name: string;
  description: string;
  price: number;
  currency: string;
  category: string;
  imageUrl: string;
  inStock: boolean;
  rating: number;
}

export interface Category {
    id: string;
    name: string;
    slug: string;
    description: string;
    itemCount: number;
}


export interface User {
    id: string;
    email: string;
    name: string;
    role: "CUSTOMER" | "ADMIN";
    createdAt: Date;
    updatedAt: Date;
    isDeleted: boolean;
}

export interface CartItem {
    product: Product;
    quantity: number;
}