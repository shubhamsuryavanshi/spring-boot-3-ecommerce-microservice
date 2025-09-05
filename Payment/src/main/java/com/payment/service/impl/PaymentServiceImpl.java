package com.payment.service.impl;

import com.payment.config.OrderFeignConfig;
import com.payment.dto.OrderDto;
import com.payment.dto.PaymentDto;
import com.payment.model.Payment;
import com.payment.repo.PaymentRepo;
import com.payment.service.PaymentService;
import com.payment.util.PaymentNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class PaymentServiceImpl implements PaymentService {

    private static final Logger log = LoggerFactory.getLogger(PaymentServiceImpl.class);
    @Autowired
    private PaymentRepo paymentRepo;

    @Autowired
    private OrderFeignConfig orderFeign;


    @Override
    public List<PaymentDto> getAllPaymentForUsers(String emailId) {

        List<Payment> userPaymentList = paymentRepo.findByEmailId(emailId);
        List<PaymentDto> paymentDtoList = new ArrayList<>();

        userPaymentList.stream().forEach(pay->{
            PaymentDto payDto = getPaymentDto(pay);
            paymentDtoList.add(payDto);
        });
        return paymentDtoList;
    }

    private PaymentDto getPaymentDto(Payment pay) {
        PaymentDto payDto = new PaymentDto();
        BeanUtils.copyProperties(pay, payDto);
        return payDto;
    }

    @Override
    public List<PaymentDto> getAllPaymentsForOrder(Integer orderId) {

        List<Payment> orderPayments = paymentRepo.findByOrderId(orderId);
        List<PaymentDto> paymentDtoList = new ArrayList<>();

        orderPayments.stream().forEach(pay->{
            PaymentDto paymentDto = getPaymentDto(pay);
            OrderDto orderDetails = getOrderDetails(paymentDto.getOrderId());
            paymentDtoList.add(paymentDto);
        });

        return paymentDtoList;
    }

    private OrderDto getOrderDetails(Integer orderId) {
        OrderDto orderDetails = orderFeign.getOrderDetialsById(orderId);
        log.info(orderDetails.toString());
        return null;
    }

    @Override
    public PaymentDto createPayment(PaymentDto paymentDto) {

        Payment payment = new Payment();
        BeanUtils.copyProperties(paymentDto,payment);

        payment.setPaymentDate(new Date());
        payment = paymentRepo.save(payment);

        BeanUtils.copyProperties(payment,paymentDto);
        return paymentDto;
    }

    @Override
    public String updatePayment(Integer id, PaymentDto paymentDto) throws PaymentNotFoundException {

        Payment payment = paymentRepo.findById(id).orElseThrow(()-> new PaymentNotFoundException("Payment not found given Id : "+id));

        payment.setUpdateDate(new Date());

        if(paymentDto.getPaymentStatus()!=null)
            payment.setPaymentStatus(paymentDto.getPaymentStatus());

        if(paymentDto.getAmount() != null)
            payment.setAmount(paymentDto.getAmount());

        paymentRepo.save(payment);

        return "Payment updated successfully!!";
    }

    @Override
    public String deletePayment(Integer id) throws PaymentNotFoundException {

        paymentRepo.findById(id).orElseThrow(()-> new PaymentNotFoundException("Payment not found given Id : "+id));

        paymentRepo.deleteById(id);
        return "Payment deleted successfully!!";
    }

    @Override
    public List<PaymentDto> getAllPayments() {
        List<Payment> orderPayments = paymentRepo.findAll();
        List<PaymentDto> paymentDtoList = new ArrayList<>();

        orderPayments.stream().forEach(pay->{
            PaymentDto paymentDto = getPaymentDto(pay);
            paymentDtoList.add(paymentDto);
        });
        return paymentDtoList;
    }
}