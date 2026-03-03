package com.shop.shop_linh_kien_be.repository;

import com.shop.shop_linh_kien_be.entity.Order;
import com.shop.shop_linh_kien_be.entity.OrderStatus;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IOrderRepository extends JpaRepository<Order, Integer>, JpaSpecificationExecutor<Order> {

    List<Order> findByUserIdOrderByCreatedDesc(Integer userId);

    List<Order> findByUserIdAndStatusOrderByCreatedDesc(Integer userId, OrderStatus status);

}
