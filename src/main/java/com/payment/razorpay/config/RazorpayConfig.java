package com.payment.razorpay.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;

@Configuration
public class RazorpayConfig {
	
	@Value("${razor.key.id}")
	private String keyId;
	
	
	@Value("${razor.key.secret}")
	private String secretKey;
	
	
	@Bean
	public RazorpayClient razorpayClient() throws RazorpayException{
		return new RazorpayClient(keyId,secretKey);
	}

}
