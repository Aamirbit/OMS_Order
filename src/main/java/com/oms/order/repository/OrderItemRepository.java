package com.oms.order.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.oms.order.entity.OrderItem;

import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    List<OrderItem> findByOrderOrderId(Long orderId);
   
}
