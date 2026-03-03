package com.shop.shop_linh_kien_be.request;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class ProductRequest {
    private Integer id;
    @NotEmpty(message = "Phải nhập tên")
    private String name;
    private String description;
    private Long price;
    private Integer quantity;
    private Integer categoryID;//10
    private Integer brandID;
}
