package com.payment.razorpay.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.payment.razorpay.DTO.CreateOrderRequest;
import com.payment.razorpay.DTO.CreateOrderResponse;
import com.payment.razorpay.DTO.PaymentVerifyRequest;
import com.payment.razorpay.service.PaymentService;
import com.razorpay.RazorpayException;

import lombok.val;
import lombok.extern.slf4j.Slf4j;


@Slf4j
@RestController
public class PaymentController {
	
	
	@Value("${razor.key.id}")
	private String keyId;
	
	@Autowired
	private PaymentService paymentService;
	
	
    @PostMapping("/create-order")
    public CreateOrderResponse createOrder(@RequestBody CreateOrderRequest createOrderRequest )
            throws RazorpayException {
    		
    	CreateOrderResponse createOrderResponse = paymentService.createOrder(createOrderRequest.getAmount(), createOrderRequest.getUserId());
    	
    	createOrderResponse.setKeyId(keyId);
    	
    	log.info("Order created Succesfully orderId: {}", createOrderResponse.getOrderId());
    	return createOrderResponse;
    }
    
    @PostMapping("/verify-payment")
    public ResponseEntity<String> verifyPayment(@RequestBody PaymentVerifyRequest request) {

        boolean isValid = paymentService.verifyPayment(
                request.getOrderId(),
                request.getPaymentId(),
                request.getSignature()
        );

        if (isValid) {
            return ResponseEntity.ok("Payment Verified Successfully");
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Invalid Payment");
        }
    }


}
