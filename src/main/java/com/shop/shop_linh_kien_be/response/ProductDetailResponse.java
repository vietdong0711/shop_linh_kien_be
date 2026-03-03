package com.shop.shop_linh_kien_be.response;

import lombok.Data;

import java.util.List;

@Data
public class ProductDetailResponse {
    private ProductResponse product;
    private List<ProductResponse> products;

    public ProductDetailResponse(ProductResponse product, List<ProductResponse> products) {
        this.product = product;
        this.products = products;
    }

}
