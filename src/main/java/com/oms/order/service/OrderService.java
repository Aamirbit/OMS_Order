package com.oms.order.service;

import java.util.List;

import com.oms.order.dto.CreateOrderRequest;
import com.oms.order.dto.OrderResponse;

public interface OrderService {

    OrderResponse createOrder(CreateOrderRequest request);

    OrderResponse getOrderById(Long id);

    List<OrderResponse> getAllOrders();
    
    OrderResponse updateOrder(Long id, CreateOrderRequest request);
    
   void deleteOrder(Long id);
}
