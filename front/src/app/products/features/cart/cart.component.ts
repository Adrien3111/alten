import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { CartService } from "app/products/data-access/cart.service";

@Component({
  selector: 'app-cart',
  templateUrl: './cart.component.html',
  styleUrls: ['./cart.component.scss'],
  standalone: true,
  imports: [CommonModule]
})
export class CartComponent {
  constructor(public cartService: CartService) {}

  removeFromCart(productId: number) {
    this.cartService.remove(productId);
  }

  getTotal(): number {
    return this.cartService.getItems().reduce((acc, item) => acc + item.price * item.quantity, 0);
  }
}