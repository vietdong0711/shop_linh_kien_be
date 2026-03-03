package com.shop.shop_linh_kien_be.service;

import com.shop.shop_linh_kien_be.request.CartRequest;
import com.shop.shop_linh_kien_be.response.CartResponse;

public interface ICartService {
    CartResponse getCart();

    void updateCartItem(CartRequest request);
}
