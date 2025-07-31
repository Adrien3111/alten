package com.example.productmanagement.controller;

import com.example.productmanagement.dto.AddToWishlistRequest;
import com.example.productmanagement.entity.User;
import com.example.productmanagement.entity.WishlistItem;
import com.example.productmanagement.service.UserService;
import com.example.productmanagement.service.WishlistService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wishlist")
public class WishlistController {
    
    @Autowired
    private WishlistService wishlistService;
    
    @Autowired
    private UserService userService;
    
    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userService.findByEmail(email);
    }
    
    @GetMapping
    public ResponseEntity<List<WishlistItem>> getWishlistItems() {
        User user = getCurrentUser();
        return ResponseEntity.ok(wishlistService.getWishlistItems(user));
    }
    
    @PostMapping
    public ResponseEntity<?> addToWishlist(@Valid @RequestBody AddToWishlistRequest request) {
        try {
            User user = getCurrentUser();
            WishlistItem wishlistItem = wishlistService.addToWishlist(user, request.getProductId());
            return ResponseEntity.ok(wishlistItem);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @DeleteMapping("/{productId}")
    public ResponseEntity<?> removeFromWishlist(@PathVariable Long productId) {
        try {
            User user = getCurrentUser();
            wishlistService.removeFromWishlist(user, productId);
            return ResponseEntity.ok().body("Product removed from wishlist");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @DeleteMapping
    public ResponseEntity<?> clearWishlist() {
        User user = getCurrentUser();
        wishlistService.clearWishlist(user);
        return ResponseEntity.ok().body("Wishlist cleared");
    }
}