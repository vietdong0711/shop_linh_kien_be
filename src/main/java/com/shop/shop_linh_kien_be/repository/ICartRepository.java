package com.shop.shop_linh_kien_be.repository;

import com.shop.shop_linh_kien_be.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ICartRepository extends JpaRepository<Cart, Integer>, JpaSpecificationExecutor<Cart> {
    Optional<Cart> findByUserId(Integer userId);
}
