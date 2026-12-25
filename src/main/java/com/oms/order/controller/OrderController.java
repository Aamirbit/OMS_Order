package com.oms.order.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.oms.order.dto.CreateOrderRequest;
import com.oms.order.dto.OrderResponse;
import com.oms.order.service.OrderService;
import com.oms.order.validation.CreateValidation;
import com.oms.order.validation.UpdateValidation;
import jakarta.validation.groups.Default;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    // Create Order
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse createOrder( @Validated({Default.class, CreateValidation.class}) @RequestBody CreateOrderRequest request) {
        return orderService.createOrder(request);
    }

    // Get Order by ID
    @GetMapping("/{id}")
    public OrderResponse getOrderById(@PathVariable("id")  Long id) {
        return orderService.getOrderById(id);
    }

    // Get All Orders
    @GetMapping
    public List<OrderResponse> getAllOrders() {
        return orderService.getAllOrders();
    }

    // Delete Order
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteOrder(@PathVariable("id") Long id) {
        orderService.deleteOrder(id);
    }
  
    //Update Order
    @PutMapping("/{id}")
    public OrderResponse updateOrder(
            @PathVariable("id") Long id,
            @Validated({Default.class, UpdateValidation.class}) @RequestBody CreateOrderRequest request) {
        return orderService.updateOrder(id, request);
    }

}
