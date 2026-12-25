package com.oms.order.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class OrderItemRequest {

	@NotBlank
    private String productId;

    @NotNull
    @Positive
    private Integer quantity;

    @NotNull
    @Positive
    private Double price;
}
