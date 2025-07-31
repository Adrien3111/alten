package com.example.productmanagement.service;

import com.example.productmanagement.entity.Product;
import com.example.productmanagement.entity.User;
import com.example.productmanagement.entity.WishlistItem;
import com.example.productmanagement.repository.ProductRepository;
import com.example.productmanagement.repository.WishlistItemRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WishlistService {
    
    @Autowired
    private WishlistItemRepository wishlistItemRepository;
    
    @Autowired
    private ProductRepository productRepository;
    
    public List<WishlistItem> getWishlistItems(User user) {
        return wishlistItemRepository.findByUser(user);
    }
    
    public WishlistItem addToWishlist(User user, Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        
        Optional<WishlistItem> existingItem = wishlistItemRepository.findByUserAndProduct(user, product);
        
        if (existingItem.isPresent()) {
            throw new RuntimeException("Product already exists in wishlist");
        }
        
        WishlistItem wishlistItem = new WishlistItem(user, product);
        return wishlistItemRepository.save(wishlistItem);
    }
    
    @Transactional
    public void removeFromWishlist(User user, Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        
        wishlistItemRepository.deleteByUserAndProduct(user, product);
    }
    
    @Transactional
    public void clearWishlist(User user) {
        List<WishlistItem> wishlistItems = wishlistItemRepository.findByUser(user);
        wishlistItemRepository.deleteAll(wishlistItems);
    }
}