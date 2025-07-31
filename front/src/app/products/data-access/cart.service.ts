import { Injectable } from '@angular/core';
import { Product } from 'app/products/data-access/product.model';

interface CartItem extends Product {
  quantity: number;
}

@Injectable({ providedIn: 'root' })
export class CartService {
  private items: CartItem[] = [];

  getItems(): CartItem[] {
    return this.items;
  }

  add(product: Product) {
    const found = this.items.find(item => item.id === product.id);
    if (found) {
      found.quantity++;
    } else {
      this.items.push({ ...product, quantity: 1 });
    }
  }

  remove(productId: number) {
    this.items = this.items.filter(item => item.id !== productId);
  }

  count(): number {
    return this.items.reduce((acc, item) => acc + item.quantity, 0);
  }

  clear() {
    this.items = [];
  }
}