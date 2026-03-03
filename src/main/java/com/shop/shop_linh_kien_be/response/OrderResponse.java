package com.shop.shop_linh_kien_be.response;

import com.shop.shop_linh_kien_be.entity.Order;
import com.shop.shop_linh_kien_be.utils.DateUtils;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class OrderResponse {
    private Integer id;
    private String status;
    private String username;
    private String fullName;
    private String phone;
    private String createdDate;
    private Long totalPrice;

    public OrderResponse(Order order) {
        this.id = order.getId();
        this.status = order.getStatus().name();
        this.createdDate = DateUtils.toDateTime(order.getCreated());
        this.username = order.getUser().getUsername();
        this.phone = order.getPhone();
        this.fullName = order.getFullName();
        this.totalPrice = order.getTotalPrice();
    }
}
