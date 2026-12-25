package com.oms.order.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.oms.order.entity.Orders;

import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Orders, Long> {

    Optional<Orders> findByOrderNumber(String orderNumber);

    boolean existsByOrderNumber(String orderNumber);
    
    @Query("SELECT COUNT(o) > 0 FROM Orders o WHERE o.orderNumber = :orderNumber")
    boolean isOrderNumberExists(@Param("orderNumber") String orderNumber);
    
    @Query(value = "SELECT * FROM orders WHERE status = :status", nativeQuery = true)
    List<Orders> findOrdersByStatus(@Param("status") String status);

}
