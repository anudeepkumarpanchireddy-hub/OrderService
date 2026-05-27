package com.Retail.OrderService.Event;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderCreatedEvent {

    private Long orderId;
    private String productName;
    private Integer quantity;
}
