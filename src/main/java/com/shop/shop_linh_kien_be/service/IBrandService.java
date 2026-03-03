package com.shop.shop_linh_kien_be.service;

import com.shop.shop_linh_kien_be.request.BrandRequest;
import com.shop.shop_linh_kien_be.response.BrandResponse;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

public interface IBrandService {
    Page<BrandResponse> load(int page, String name, String description);

    void deleteById(Integer id);

    void createOrUpdate(BrandRequest request, MultipartFile file);

    BrandResponse findByID(int id);
}
