package com.shop.shop_linh_kien_be.service;

import com.shop.shop_linh_kien_be.request.CategoryRequest;
import com.shop.shop_linh_kien_be.response.CategoryResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ICategoryService {
    Page<CategoryResponse> load(int page, String name, String description);

    void deleteById(Integer id);

    void createOrUpdate(@Valid CategoryRequest request);

    CategoryResponse findByID(int id);
}
