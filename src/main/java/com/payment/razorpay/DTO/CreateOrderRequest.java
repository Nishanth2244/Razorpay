package com.payment.razorpay.DTO;

import lombok.Data;

@Data
public class CreateOrderRequest {
	
	private Long amount;
    private Long userId;

}
