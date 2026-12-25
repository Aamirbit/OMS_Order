package com.oms.order.entity;

import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "order_events")
@Getter
@Setter
@NoArgsConstructor
public class OrderEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long eventId;

    @Column(name = "order_id", nullable = false)
    private Long orderId;

    @Column(name = "event_type", nullable = false)
    private String eventType;   // ORDER_CREATED, PAYMENT_COMPLETED, INVENTORY_RESERVED

    @Column(name = "payload", columnDefinition = "TEXT")
    private String payload;     // JSON data if needed

    @Column(name = "status", nullable = false)
    private String status;      // PUBLISHED, CONSUMED, FAILED

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;
}

