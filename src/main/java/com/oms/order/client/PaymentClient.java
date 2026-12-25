package com.oms.order.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.oms.order.client.dto.PaymentStatusResponse;

//when not using any SD use the below config in the @FeignClient
/*@FeignClient(
    name = "payment-service",
    url = "http://localhost:9014",
    path = "/api/payments"
)*/
@FeignClient(name = "microservice-oms-payment", path = "/api/payments")
public interface PaymentClient {

	@GetMapping("/order/{orderId}/status")
	PaymentStatusResponse getPaymentStatusByOrderId(@PathVariable Long orderId);
}