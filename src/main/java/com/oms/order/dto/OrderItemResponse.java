package com.oms.order.dto;

import lombok.Data;

@Data
public class OrderItemResponse {

    private Long orderItemId;
    private String productId;
    private Integer quantity;
    private Double price;
}
