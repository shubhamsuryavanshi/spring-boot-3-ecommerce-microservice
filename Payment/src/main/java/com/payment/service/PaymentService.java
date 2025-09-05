package com.payment.service;

import com.payment.dto.PaymentDto;
import com.payment.util.PaymentNotFoundException;

import java.util.List;

public interface PaymentService {
    List<PaymentDto> getAllPaymentForUsers(String emailId);

    List<PaymentDto> getAllPaymentsForOrder(Integer orderId);

    PaymentDto createPayment(PaymentDto paymentDto);

    String updatePayment(Integer id, PaymentDto paymentDto) throws PaymentNotFoundException;

    String deletePayment(Integer id) throws PaymentNotFoundException;

    List<PaymentDto> getAllPayments();
}
