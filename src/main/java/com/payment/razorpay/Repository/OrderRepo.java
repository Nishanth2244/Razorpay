package com.payment.razorpay.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.payment.razorpay.entity.OrderEntity;
import com.razorpay.Order;

public interface OrderRepo extends JpaRepository<OrderEntity, Long>{

}
