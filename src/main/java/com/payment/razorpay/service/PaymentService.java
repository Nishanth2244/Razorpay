package com.payment.razorpay.service;

import java.time.LocalDateTime;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.payment.razorpay.DTO.CreateOrderResponse;
import com.payment.razorpay.Repository.OrderRepo;
import com.payment.razorpay.entity.OrderEntity;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.razorpay.Utils;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class PaymentService {
	
	@Autowired
	private RazorpayClient razorpayClient;
	
	@Autowired
	private OrderRepo orderRepo;
	
	@Value("${razor.key.secret}")
	private String secretKey;

	public CreateOrderResponse createOrder(Long amount, Long userId) throws RazorpayException {
		
		JSONObject orderReq = new JSONObject();
		
		orderReq.put("amount", amount * 100);
		orderReq.put("currency", "INR");
		orderReq.put("receipt", String.valueOf(System.currentTimeMillis()));
		
		
		Order creatOrder = razorpayClient.orders.create(orderReq);
		
		OrderEntity orderEntity = new OrderEntity();
		orderEntity.setAmount(amount);
		orderEntity.setCurrency("INR");
		orderEntity.setRazorpayOrderId(creatOrder.get("id"));
		orderEntity.setStatus("CREATED");
		orderEntity.setUserId(userId);
		orderEntity.setCreatedTime(LocalDateTime.now());
		
		orderRepo.save(orderEntity);
		
		CreateOrderResponse createOrderResponse = new CreateOrderResponse();
		
		createOrderResponse.setAmount(amount);
		createOrderResponse.setOrderId(creatOrder.get("id"));
		
		
		return createOrderResponse;
	}
	
	
	@Transactional
	public boolean verifyPayment(String razorpayOrderId, String razorpayPaymentId, String razorpaySignature) {

    try {

        JSONObject verifyRequest = new JSONObject();
        verifyRequest.put("razorpay_order_id", razorpayOrderId);
        verifyRequest.put("razorpay_payment_id", razorpayPaymentId);
        verifyRequest.put("razorpay_signature", razorpaySignature);

        boolean isValid = Utils.verifyPaymentSignature(verifyRequest, secretKey);

        return isValid;

    } catch (Exception e) {
        log.error("Payment verification failed: {}", e.getMessage());
        return false;
    }
}

	
}
