package com.oms.order.enums;

public enum OrderStatus {

    CREATED,           // Order created, no payment started
    PROCESSING,   // Payment initiated but not completed
    CONFIRMED,         // Payment fully successful
    SHIPPED, 
    DELIVERED,   // All payment attempts failed
    CANCELLED          // Order cancelled by user/system
}