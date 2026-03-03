package com.shop.shop_linh_kien_be.request;

import com.shop.shop_linh_kien_be.entity.Order;
import com.shop.shop_linh_kien_be.entity.OrderStatus;
import com.shop.shop_linh_kien_be.entity.User;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class OrderRequest {
    private List<OrderItemRequest> orderItems;

    private String fullName;
    private String email;
    private String phone;
    private String address;

    public Order asOrder(User user) {
        Order order = new Order();
        order.setUser(user);
        order.setFullName(fullName);
        order.setEmail(email);
        order.setPhone(phone);
        order.setShippingAddress(address);
        order.setStatus(OrderStatus.ORDER);
        return order;
    }
}
