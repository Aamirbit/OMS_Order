package com.oms.order.dto;

import java.time.LocalDateTime;
import java.util.List;

import com.oms.order.enums.OrderStatus;

import lombok.Data;

@Data
public class OrderResponse {

    private Long orderId;
    private String orderNumber;
    private String customerId;
    private OrderStatus status;
    private Double totalAmount;
    private LocalDateTime createdAt;
    private List<OrderItemResponse> orderItems;
}
