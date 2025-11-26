package com.example.cakefactory.order.service;

import com.example.cakefactory.catalog.entity.Product;
import com.example.cakefactory.catalog.service.ProductService;
import com.example.cakefactory.customer.entity.Customer;
import com.example.cakefactory.customer.service.CustomerService;
import com.example.cakefactory.notification.service.NotificationService;
import com.example.cakefactory.order.controller.CreateOrderItemRequest;
import com.example.cakefactory.order.controller.CreateOrderRequest;
import com.example.cakefactory.order.entity.Order;
import com.example.cakefactory.order.entity.OrderItem;
import com.example.cakefactory.order.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerService customerService;
    private final ProductService productService;
    private final NotificationService notificationService;

    public OrderService(OrderRepository orderRepository,
                        CustomerService customerService,
                        ProductService productService,
                        NotificationService notificationService) {
        this.orderRepository = orderRepository;
        this.customerService = customerService;
        this.productService = productService;
        this.notificationService = notificationService;
    }

    public Order createOrder(CreateOrderRequest request) {
        if (request.getCustomerId() == null) {
            throw new IllegalArgumentException("customerId is required");
        }
        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one item");
        }

        Customer customer = customerService.findById(request.getCustomerId());

        Order order = new Order();
        order.setCreatedAt(LocalDateTime.now());
        order.setPickupTime(request.getPickupTime());
        order.setStatus("NEW");
        order.setCustomerId(customer.getId());
        order.setCustomerName(customer.getName());
        order.setCustomerPhone(customer.getPhone());
        order.setComment(request.getComment());

        List<OrderItem> items = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (CreateOrderItemRequest itemReq : request.getItems()) {
            Product product = productService.getById(itemReq.getProductId());

            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProductId(product.getId());
            item.setProductName(product.getName());
            item.setUnitPrice(product.getBasePrice());
            item.setQuantity(itemReq.getQuantity());

            BigDecimal lineTotal = product.getBasePrice()
                    .multiply(BigDecimal.valueOf(itemReq.getQuantity()));
            item.setLineTotal(lineTotal);

            total = total.add(lineTotal);
            items.add(item);
        }

        order.setItems(items);
        order.setTotalPrice(total);

        Order saved = orderRepository.save(order);

        // уведомление о создании заказа
        notificationService.notifyOrderStatusChange(
                saved.getId(),
                saved.getCustomerId(),
                saved.getCustomerPhone(),
                saved.getStatus() // "NEW"
        );

        return saved;
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found: " + id));
    }

    public List<Order> list(String status, Long customerId) {
        if (status != null && !status.isBlank()) {
            return orderRepository.findByStatus(status);
        }
        if (customerId != null) {
            return orderRepository.findByCustomerId(customerId);
        }
        return orderRepository.findAll();
    }

    public Order updateStatus(Long id, String newStatus) {
        Order order = getOrderById(id);
        order.setStatus(newStatus);
        Order saved = orderRepository.save(order);

        // уведомление об изменении статуса
        notificationService.notifyOrderStatusChange(
                saved.getId(),
                saved.getCustomerId(),
                saved.getCustomerPhone(),
                newStatus
        );

        return saved;
    }

}
