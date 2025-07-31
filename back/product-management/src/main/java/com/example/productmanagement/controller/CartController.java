package com.example.productmanagement.controller;

import com.example.productmanagement.dto.AddToCartRequest;
import com.example.productmanagement.entity.CartItem;
import com.example.productmanagement.entity.User;
import com.example.productmanagement.service.CartService;
import com.example.productmanagement.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {
    
    @Autowired
    private CartService cartService;
    
    @Autowired
    private UserService userService;
    
    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userService.findByEmail(email);
    }
    
    @GetMapping
    public ResponseEntity<List<CartItem>> getCartItems() {
        User user = getCurrentUser();
        return ResponseEntity.ok(cartService.getCartItems(user));
    }
    
    @PostMapping
    public ResponseEntity<?> addToCart(@Valid @RequestBody AddToCartRequest request) {
        try {
            User user = getCurrentUser();
            CartItem cartItem = cartService.addToCart(user, request.getProductId(), request.getQuantity());
            return ResponseEntity.ok(cartItem);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @PutMapping("/{productId}")
    public ResponseEntity<?> updateCartItem(@PathVariable Long productId, @Valid @RequestBody AddToCartRequest request) {
        try {
            User user = getCurrentUser();
            CartItem cartItem = cartService.updateCartItem(user, productId, request.getQuantity());
            return ResponseEntity.ok(cartItem);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @DeleteMapping("/{productId}")
    public ResponseEntity<?> removeFromCart(@PathVariable Long productId) {
        try {
            User user = getCurrentUser();
            cartService.removeFromCart(user, productId);
            return ResponseEntity.ok().body("Product removed from cart");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @DeleteMapping
    public ResponseEntity<?> clearCart() {
        User user = getCurrentUser();
        cartService.clearCart(user);
        return ResponseEntity.ok().body("Cart cleared");
    }
}