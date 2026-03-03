package com.shop.shop_linh_kien_be.response;

import com.shop.shop_linh_kien_be.entity.Category;
import lombok.Data;

@Data
public class CategoryResponse {
    private Integer id;
    private String name;
    private String code;
    private String description;
    private String icon;

    public CategoryResponse(Category category) {
        this.id = category.getId();
        this.code = category.getCode();
        this.name = category.getName();
        this.description = category.getDescription();
        this.icon = category.getIcon();
    }
}
