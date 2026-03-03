package com.shop.shop_linh_kien_be.repository;

import com.shop.shop_linh_kien_be.entity.FeaturedStatus;
import com.shop.shop_linh_kien_be.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Map;

@Repository
public interface IProductRepository extends JpaRepository<Product, Integer>, JpaSpecificationExecutor<Product> {
    List<Product> findByFeatured(FeaturedStatus featured);

    List<Product> findByCategoryId(Integer categoryId);

    List<Product> findByIdIn(Collection<Integer> ids);

    List<Product> findByQuantityLessThan(Integer quantity);
}
