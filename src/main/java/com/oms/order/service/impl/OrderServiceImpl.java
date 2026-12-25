package com.oms.order.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.oms.order.client.PaymentClient;
import com.oms.order.client.dto.PaymentStatusResponse;
import com.oms.order.dto.CreateOrderRequest;
import com.oms.order.dto.OrderItemRequest;
import com.oms.order.dto.OrderItemResponse;
import com.oms.order.dto.OrderResponse;
import com.oms.order.entity.OrderItem;
import com.oms.order.entity.Orders;
import com.oms.order.enums.OrderStatus;
import com.oms.order.exception.OrderNotFoundException;
import com.oms.order.repository.OrderRepository;
import com.oms.order.service.OrderService;
import java.util.logging.Logger;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderServiceImpl implements OrderService {

    private static final Logger logger = Logger.getLogger(OrderServiceImpl.class.getName());

    private final OrderRepository orderRepository;
    private final PaymentClient paymentClient;

    
    @Override
    public OrderResponse createOrder(CreateOrderRequest request) {

        Orders order = new Orders();
        order.setOrderNumber(request.getOrderNumber());
        order.setCustomerId(request.getCustomerId());
        order.setStatus(OrderStatus.CREATED);
        order.setTotalAmount(request.getTotalAmount());
        order.setCreatedAt(LocalDateTime.now());

        for (OrderItemRequest itemReq : request.getOrderItems()) {
            OrderItem item = new OrderItem();
            item.setProductId(itemReq.getProductId());
            item.setQuantity(itemReq.getQuantity());
            item.setPrice(itemReq.getPrice());
            order.addItem(item); // sets both sides
        }

        Orders savedOrder = orderRepository.save(order);
        return mapToResponse(savedOrder);
    }

    @Override
    public OrderResponse getOrderById(Long id) {
        Orders order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("Order not found with id " + id));
       if (order.getStatus() != OrderStatus.CONFIRMED) {

        try{
            PaymentStatusResponse paymentStatus =
                paymentClient.getPaymentStatusByOrderId(id);
            logger.info("Payment status for order " + id + ": " + paymentStatus);
            if("SUCCESS".equals(paymentStatus.getLastPaymentStatus())){
                 order.setStatus(OrderStatus.CONFIRMED);
            }   
            else if("FAILED".equals(paymentStatus.getLastPaymentStatus())){
                 order.setStatus(OrderStatus.CANCELLED); 
            }
            else{
                order.setStatus(OrderStatus.CREATED);
            }
            orderRepository.save(order);

        }
        catch (Exception e) {
            order.setStatus(OrderStatus.CREATED);
        }
       
    }
        return mapToResponse(order);
    }

    @Override
    public List<OrderResponse> getAllOrders() {
         return orderRepository.findAll()
                .stream()
                .map(this::mapToResponse)	
                .collect(Collectors.toList());
    }

    @Override
    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }
    
    @Override
    public OrderResponse updateOrder(Long id, CreateOrderRequest request) {

        Orders order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("Order not found with id " + id));

        order.setOrderNumber(request.getOrderNumber());
        order.setCustomerId(request.getCustomerId());
        order.setStatus(request.getStatus());
        order.setTotalAmount(request.getTotalAmount());
        order.setUpdatedAt(LocalDateTime.now());
        order.getItems().clear(); // remove old items
       
        for (OrderItemRequest itemReq : request.getOrderItems()) {
            OrderItem item = new OrderItem();
            item.setProductId(itemReq.getProductId());
            item.setQuantity(itemReq.getQuantity());
            item.setPrice(itemReq.getPrice());
            order.addItem(item);
        }

        Orders updated = orderRepository.save(order);
        return mapToResponse(updated);
    }


    // ---------------- Mapping From Entity To DTO Response ----------------

    private OrderResponse mapToResponse(Orders order) {
        OrderResponse response = new OrderResponse();
        response.setOrderId(order.getOrderId());
        response.setOrderNumber(order.getOrderNumber());
        response.setCustomerId(order.getCustomerId());
        response.setStatus(order.getStatus());
        response.setTotalAmount(order.getTotalAmount());
        response.setCreatedAt(order.getCreatedAt());

        List<OrderItemResponse> items = order.getItems().stream().map(item -> {
            OrderItemResponse dto = new OrderItemResponse();
            dto.setOrderItemId(item.getOrderItemId());
            dto.setProductId(item.getProductId());
            dto.setQuantity(item.getQuantity());
            dto.setPrice(item.getPrice());
            return dto;
        }).collect(Collectors.toList());

        response.setOrderItems(items);
        return response;
    }
}
