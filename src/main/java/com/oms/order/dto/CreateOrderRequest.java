package com.oms.order.dto;

import java.util.List;

import com.oms.order.enums.OrderStatus;
import com.oms.order.validation.CreateValidation;
import com.oms.order.validation.UpdateValidation;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class CreateOrderRequest {

	 	@NotBlank
	    private String orderNumber;

	    @NotBlank
	    private String customerId;

	    @NotNull(groups=UpdateValidation.class)
	    @Null(groups=CreateValidation.class)
	    private OrderStatus status;

	    @NotNull
	    @Positive
	    private Double totalAmount;

	    @NotEmpty
	    @Valid
	    private List<OrderItemRequest> orderItems;
}
