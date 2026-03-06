package com.payment.razorpay.DTO;

import lombok.Data;

@Data
public class CreateOrderResponse {

    private String orderId;
    private Long amount;
    private String keyId;

}
