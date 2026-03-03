package com.shop.shop_linh_kien_be.service;

import com.shop.shop_linh_kien_be.entity.Order;
import com.shop.shop_linh_kien_be.request.OrderRequest;
import com.shop.shop_linh_kien_be.response.OrderDetailResponse;
import com.shop.shop_linh_kien_be.response.OrderResponse;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;

public interface IOrderService {
    void createOrder(OrderRequest request);

    List<OrderResponse> getAllOrdersByUser(String status);

    void changeStatus(Integer id, String status);

    OrderDetailResponse getOrderDetail(Integer id);

    Page<OrderResponse> getAllOrdersByAdmin(int page, String fullName, String username, String phone, String status, String orderDateStart, String orderDateEnd);

    void changeStatusInAdmin(Integer id, String status);

    List<OrderResponse> revenue(String from, String to);
}
