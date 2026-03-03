package com.shop.shop_linh_kien_be.service;

import com.shop.shop_linh_kien_be.request.ProductRequest;
import com.shop.shop_linh_kien_be.response.PreProductResponse;
import com.shop.shop_linh_kien_be.response.ProductDetailResponse;
import com.shop.shop_linh_kien_be.response.ProductResponse;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface IProductService {
    Page<ProductResponse> findAll(int page, String name, Integer categoryId, Integer brandId);

    void deleteById(Integer id);

    ProductResponse findByID(int id);

    PreProductResponse initPre();

    void createOrUpdate(ProductRequest productRequest, MultipartFile file);

    ProductDetailResponse getProductDetail(int id);

    Page<ProductResponse> getProductsInShop(int page, String name, String categoryCode, List<String> brandCodes, Integer minPrice, Integer maxPrice);

    List<ProductResponse> lowStock();
}
