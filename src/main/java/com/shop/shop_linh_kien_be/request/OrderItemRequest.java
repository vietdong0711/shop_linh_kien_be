package com.shop.shop_linh_kien_be.request;

import com.shop.shop_linh_kien_be.entity.Order;
import com.shop.shop_linh_kien_be.entity.OrderItem;
import com.shop.shop_linh_kien_be.entity.Product;
import lombok.Data;

@Data
public class OrderItemRequest {
    private Integer productId;
    private Integer price;
    private Integer quantity;

    public OrderItem asOrderItem(Order order, Product product, Integer quantity) {
        OrderItem orderItem = new OrderItem();
        orderItem.setOrder(order);
        orderItem.setProduct(product);
        orderItem.setQuantity(quantity);
        orderItem.setPrice(product.getPrice());
        return orderItem;
    }
}
