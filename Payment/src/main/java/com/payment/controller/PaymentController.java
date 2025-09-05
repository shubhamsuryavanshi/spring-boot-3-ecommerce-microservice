package com.payment.controller;

import com.payment.dto.PaymentDto;
import com.payment.service.PaymentService;
import com.payment.util.PaymentNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;


    @GetMapping
    public ResponseEntity<List<PaymentDto>> getAllPayments(){
        return new ResponseEntity<>(paymentService.getAllPayments(),HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<PaymentDto> createPayment( @RequestBody PaymentDto paymentDto) {
        return new ResponseEntity<>(paymentService.createPayment(paymentDto), HttpStatus.OK);
    }

    @GetMapping("/user/{emailId}")
    public ResponseEntity<List<PaymentDto>> getAllPayments(@PathVariable  String emailId){
        return new ResponseEntity<>(paymentService.getAllPaymentForUsers(emailId), HttpStatus.OK);
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<PaymentDto>> getAllPaymentsForOrder(@PathVariable  Integer orderId){
        return new ResponseEntity<>(paymentService.getAllPaymentsForOrder(orderId), HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updatePayment(@PathVariable Integer id, @RequestBody PaymentDto paymentDto) throws PaymentNotFoundException {
        return  new ResponseEntity<>(paymentService.updatePayment(id,paymentDto), HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deletePayment(@PathVariable Integer id) throws PaymentNotFoundException {
        return new ResponseEntity<>(paymentService.deletePayment(id), HttpStatus.OK);
    }
}