package com.shop.shop_linh_kien_be.request;

import lombok.Data;

@Data
public class CartRequest {
    private Integer productId;
    private Integer quantity;
}
