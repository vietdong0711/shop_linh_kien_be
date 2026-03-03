package com.shop.shop_linh_kien_be.service.impl;

import com.shop.shop_linh_kien_be.entity.DeletedStatus;
import com.shop.shop_linh_kien_be.entity.FeaturedStatus;
import com.shop.shop_linh_kien_be.repository.IBrandRepository;
import com.shop.shop_linh_kien_be.repository.ICategoryRepository;
import com.shop.shop_linh_kien_be.repository.IProductRepository;
import com.shop.shop_linh_kien_be.response.BrandResponse;
import com.shop.shop_linh_kien_be.response.CategoryResponse;
import com.shop.shop_linh_kien_be.response.HomeResponse;
import com.shop.shop_linh_kien_be.response.ProductResponse;
import com.shop.shop_linh_kien_be.service.IHomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HomeServiceImpl implements IHomeService {

    @Autowired
    private IProductRepository productRepository;

    @Autowired
    private IBrandRepository brandRepository;

    @Autowired
    private ICategoryRepository categoryRepository;

    @Override
    public HomeResponse home() {
        List<ProductResponse> products = productRepository.findByFeatured(FeaturedStatus.FEATURED).stream().map(ProductResponse::new).toList();
        List<CategoryResponse> categories = categoryRepository.findByDeleted(DeletedStatus.NOT_DELETED).stream().map(CategoryResponse::new).toList();
        List<BrandResponse> brands = brandRepository.findByDeleted(DeletedStatus.NOT_DELETED).stream().map(BrandResponse::new).toList();
        return new HomeResponse(products, categories, brands);
    }
}
