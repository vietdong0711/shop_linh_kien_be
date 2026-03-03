package com.shop.shop_linh_kien_be.response;

import com.shop.shop_linh_kien_be.entity.CartItem;
import lombok.Data;

@Data
public class CartItemResponse {
    private Integer id;
    private Integer productId;
    private String imageUrl;
    private String productName;
    private Integer quantityInStock;
    private Integer quantity;
    private Long price;

    public CartItemResponse(CartItem cartItem) {
        this.id = cartItem.getId();
        this.productId = cartItem.getProduct().getId();
        this.imageUrl = cartItem.getProduct().getImageUrl();
        this.productName = cartItem.getProduct().getName();
        this.quantityInStock = cartItem.getProduct().getQuantity();
        this.quantity = cartItem.getQuantity();
        this.price = cartItem.getProduct().getPrice();
    }
}
