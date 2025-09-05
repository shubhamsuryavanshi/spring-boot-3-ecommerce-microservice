package com.payment.repo;

import com.payment.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepo extends JpaRepository<Payment,Integer> {

    List<Payment> findByEmailId(String emailId);

    List<Payment> findByOrderId(Integer orderId);
}