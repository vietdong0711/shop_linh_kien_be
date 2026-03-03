package com.shop.shop_linh_kien_be.request;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class CategoryRequest {
    private Integer id;
    @NotEmpty(message = "Phải nhập icon")
    private String icon;
    @NotEmpty(message = "Phải nhập tên")
    private String name;
    private String code;
    private String description;
}
