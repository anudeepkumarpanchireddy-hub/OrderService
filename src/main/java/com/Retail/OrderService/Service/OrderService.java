package com.Retail.OrderService.Service;

import com.Retail.OrderService.Entity.Order;
import com.Retail.OrderService.Event.OrderCreatedEvent;
import com.Retail.OrderService.Repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate;

    public Order createOrder(Order order) {

        order.setStatus("CREATED");

        Order savedOrder = orderRepository.save(order);

        OrderCreatedEvent event = OrderCreatedEvent.builder()
                .orderId(savedOrder.getId())
                .productName(savedOrder.getProductName())
                .quantity(savedOrder.getQuantity())
                .build();

        kafkaTemplate.send("order-created", event);

        return savedOrder;
    }
}
