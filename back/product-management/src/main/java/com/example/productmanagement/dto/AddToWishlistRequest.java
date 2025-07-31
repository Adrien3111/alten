package com.example.productmanagement.dto;

import jakarta.validation.constraints.NotNull;

public class AddToWishlistRequest {
    @NotNull(message = "Product ID is required")
    private Long productId;
    
    // Constructors
    public AddToWishlistRequest() {}
    
    public AddToWishlistRequest(Long productId) {
        this.productId = productId;
    }
    
    // Getters and Setters
    public Long getProductId() { 
        return productId; 
    }
    
    public void setProductId(Long productId) { 
        this.productId = productId; 
    }
}