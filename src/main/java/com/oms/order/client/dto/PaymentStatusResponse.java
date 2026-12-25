package com.oms.order.client.dto;

import lombok.Data;



@Data
public class PaymentStatusResponse {

    private Long orderId;
    private String lastPaymentStatus;

}
