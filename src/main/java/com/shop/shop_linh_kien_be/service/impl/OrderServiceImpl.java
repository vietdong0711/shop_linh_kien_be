package com.shop.shop_linh_kien_be.service.impl;

import com.shop.shop_linh_kien_be.entity.Cart;
import com.shop.shop_linh_kien_be.entity.Order;
import com.shop.shop_linh_kien_be.entity.OrderItem;
import com.shop.shop_linh_kien_be.entity.OrderStatus;
import com.shop.shop_linh_kien_be.entity.Product;
import com.shop.shop_linh_kien_be.entity.User;
import com.shop.shop_linh_kien_be.repository.ICartItemRepository;
import com.shop.shop_linh_kien_be.repository.ICartRepository;
import com.shop.shop_linh_kien_be.repository.IOrderItemRepository;
import com.shop.shop_linh_kien_be.repository.IOrderRepository;
import com.shop.shop_linh_kien_be.repository.IProductRepository;
import com.shop.shop_linh_kien_be.repository.IUserRepository;
import com.shop.shop_linh_kien_be.request.OrderItemRequest;
import com.shop.shop_linh_kien_be.request.OrderRequest;
import com.shop.shop_linh_kien_be.response.OrderDetailResponse;
import com.shop.shop_linh_kien_be.response.OrderItemResponse;
import com.shop.shop_linh_kien_be.response.OrderResponse;
import com.shop.shop_linh_kien_be.security.CustomUserDetail;
import com.shop.shop_linh_kien_be.service.IOrderService;
import com.shop.shop_linh_kien_be.utils.DateUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional
public class OrderServiceImpl implements IOrderService {

    @Autowired
    private IUserRepository userRepository;

    @Autowired
    private IOrderRepository orderRepository;

    @Autowired
    private IOrderItemRepository orderItemRepository;

    @Autowired
    private ICartItemRepository cartItemRepository;

    @Autowired
    private ICartRepository cartRepository;

    @Autowired
    private IProductRepository productRepository;

    @Override
    public void createOrder(OrderRequest request) {
        Integer userId = ((CustomUserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getId();
        Cart cart = cartRepository.findByUserId(userId).orElseThrow(() -> new RuntimeException("Cart not found"));
        User user = userRepository.findById(userId).get();
        Order order = request.asOrder(user);
        Long totalPrice = request.getOrderItems().stream().mapToLong(item -> (long) item.getQuantity() * item.getPrice()).sum();
        order.setTotalPrice(totalPrice);
        List<Integer> productIds = request.getOrderItems().stream().map(OrderItemRequest::getProductId).distinct().toList();
        Map<Integer, Product> mapProductById = productRepository.findByIdIn(productIds).stream()
                .collect(Collectors.toMap(Product::getId, p -> p));
        List<OrderItem> orderItems = request.getOrderItems().stream()
                .map(i -> i.asOrderItem(order, mapProductById.get(i.getProductId()), i.getQuantity())).toList();

        orderRepository.save(order);
        orderItemRepository.saveAll(orderItems);

        //delete cartItems
        cartItemRepository.deleteByCartId(cart.getId());
        cartRepository.delete(cart);
    }

    @Override
    public List<OrderResponse> getAllOrdersByUser(String status) {
        Integer userId = ((CustomUserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getId();
        List<Order> orders = new ArrayList<>();
        if ("ALL".equals(status)) {
            orders = orderRepository.findByUserIdOrderByCreatedDesc(userId);
        } else {
            orders = orderRepository.findByUserIdAndStatusOrderByCreatedDesc(userId, OrderStatus.valueOf(status));
        }
        return orders.stream().map(OrderResponse::new).collect(Collectors.toList());
    }

    @Override
    public void changeStatus(Integer id, String status) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));
        OrderStatus oldStatus = order.getStatus();
        if (OrderStatus.CANCELLED == OrderStatus.valueOf(status) && oldStatus == OrderStatus.ORDER) {
            order.setStatus(OrderStatus.valueOf(status));
        }
        orderRepository.save(order);
    }

    @Override
    public OrderDetailResponse getOrderDetail(Integer id) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));
        List<OrderItemResponse> orderItemResponses = orderItemRepository.findByOrderId(order.getId()).stream()
                .map(OrderItemResponse::new).toList();
        return new OrderDetailResponse(order, orderItemResponses);
    }

    @Override
    public Page<OrderResponse> getAllOrdersByAdmin(int page, String fullName, String username, String phone, String status, String orderDateStart, String orderDateEnd) {
        Pageable pageable = PageRequest.of(page, 10, Sort.by("id").descending());
        Specification<Order> spec = (root, query, cb) -> cb.conjunction();

        if (StringUtils.isNotEmpty(fullName)) {
            spec = spec.and((root, query, cb) ->
                    cb.like(cb.lower(root.get("user").get("fullName")), "%" + fullName.toLowerCase() + "%"));
        }

        if (StringUtils.isNotEmpty(username)) {
            spec = spec.and((root, query, cb) ->
                    cb.like(cb.lower(root.get("user").get("username")), "%" + username.toLowerCase() + "%"));
        }

        if (StringUtils.isNotEmpty(phone)) {
            spec = spec.and((root, query, cb) ->
                    cb.like(cb.lower(root.get("user").get("phone")), "%" + phone.toLowerCase() + "%"));
        }

        if (StringUtils.isNotEmpty(status)) {
            spec = spec.and((root, query, cb) ->
                    cb.like(cb.lower(root.get("status")), "%" + status.toLowerCase() + "%"));
        }

        if (StringUtils.isNotEmpty(orderDateStart)) {
            spec = spec.and((root, query, cb) ->
                    cb.greaterThanOrEqualTo(root.get("created"), DateUtils.plusDate(orderDateStart, 0)));
        }

        if (StringUtils.isNotEmpty(orderDateEnd)) {
            spec = spec.and((root, query, cb) ->
                    cb.lessThan(root.get("created"), DateUtils.plusDate(orderDateEnd, 1)));
        }

        Page<Order> orderPage = orderRepository.findAll(spec, pageable);
        return orderPage.map(OrderResponse::new);
    }

    @Override
    public void changeStatusInAdmin(Integer id, String status) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));
        OrderStatus oldStatus = order.getStatus();
        OrderStatus newStatus = OrderStatus.valueOf(status);
        order.setStatus(OrderStatus.valueOf(status));
        // TH thay đổi trạng thái khi giao hàng thành công
        List<OrderItem> items = orderItemRepository.findByOrderId(order.getId());
        Map<Integer, Integer> mapQuantityByProductId = items.stream().collect(Collectors.toMap(i -> i.getProduct().getId(), i -> i.getQuantity()));
        if (oldStatus == OrderStatus.SHIPPING && newStatus == OrderStatus.DELIVERED) {
            List<Product> productChanges = items.stream().map(OrderItem::getProduct).toList();
            for (Product p : productChanges) {
                int qty = mapQuantityByProductId.getOrDefault(p.getId(), 0);
                if (p.getQuantity() < qty) {
                    throw new RuntimeException("Sản phẩm " + p.getName() + " không đủ tồn kho!");
                }
                p.setQuantity(p.getQuantity() - qty);
            }
            productRepository.saveAll(productChanges);
        }
        orderRepository.save(order);
    }

    @Override
    public List<OrderResponse> revenue(String from, String to) {
        Specification<Order> spec = (root, query, cb) -> cb.conjunction();
        spec = spec.and((root, query, cb) ->
                cb.equal(root.get("status"), OrderStatus.DELIVERED));

        if (StringUtils.isNotEmpty(from)) {
            spec = spec.and((root, query, cb) ->
                    cb.greaterThanOrEqualTo(root.get("created"), DateUtils.plusDate(from, 0)));
        }

        if (StringUtils.isNotEmpty(to)) {
            spec = spec.and((root, query, cb) ->
                    cb.lessThan(root.get("created"), DateUtils.plusDate(to, 1)));
        }

        List<Order> orders = orderRepository.findAll(spec);
        return orders.stream().map(OrderResponse::new).toList();
    }
}
