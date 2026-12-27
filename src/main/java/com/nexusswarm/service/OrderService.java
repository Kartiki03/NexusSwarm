package com.nexusswarm.service;

import com.nexusswarm.dto.OrderRequest;
import com.nexusswarm.entity.Order;
import com.nexusswarm.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
@Transactional
public class OrderService {

    private final OrderRepository orderRepository;
    private final ActivityService activityService;
    private final Random random = new Random();

    public OrderService(OrderRepository orderRepository, ActivityService activityService) {
        this.orderRepository = orderRepository;
        this.activityService = activityService;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAllByOrderByCreatedAtDesc();
    }

    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    public Order createOrder(OrderRequest request) {
        String orderNum = request.getOrderNumber();
        if (orderNum == null || orderNum.trim().isEmpty()) {
            orderNum = "ORD-" + (8800 + random.nextInt(1200));
        }

        Order order = new Order(
                orderNum.trim(),
                request.getCustomerName().trim(),
                request.getTotalItems() != null ? request.getTotalItems() : 1,
                request.getTotalValue() != null ? request.getTotalValue().trim() : "₹0",
                request.getStage() != null ? request.getStage() : 0,
                request.getEta() != null ? request.getEta().trim() : "Today, 5:00pm"
        );
        Order saved = orderRepository.save(order);
        activityService.log("New order placed: <b>" + saved.getOrderNumber() + "</b> (" + saved.getCustomerName() + ")", "var(--amber)");
        return saved;
    }

    public Order advanceOrderStage(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found with ID: " + id));

        boolean advanced = order.advanceStage();
        if (advanced) {
            Order saved = orderRepository.save(order);
            String color = saved.getStage() == 4 ? "var(--green)" : "var(--amber)";
            activityService.log("Order <b>" + saved.getOrderNumber() + "</b> moved to <b>" + saved.getStageName() + "</b>", color);
            return saved;
        }
        return order;
    }

    public void deleteOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found with ID: " + id));
        orderRepository.delete(order);
        activityService.log("Order cancelled/deleted: <b>" + order.getOrderNumber() + "</b>", "var(--red)");
    }

    public long getOpenOrdersCount() {
        return orderRepository.countByStageLessThan(4);
    }
}
