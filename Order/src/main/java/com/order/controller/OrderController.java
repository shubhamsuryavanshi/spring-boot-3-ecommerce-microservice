package com.order.controller;

import com.order.dto.OrderDto;
import com.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping
    public ResponseEntity<List<OrderDto>> getOrders(){
        return new ResponseEntity(orderService.getAllOrders(), HttpStatus.OK);
    }

    @GetMapping("/userOrders/{emailId}")
    public ResponseEntity<List<OrderDto>> getUserOrders(@PathVariable  String emailId) {
        return new ResponseEntity<>(orderService.getUserOrders(emailId), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<OrderDto> saveOrder(@RequestBody OrderDto orderDto) throws Exception {
        return new ResponseEntity(orderService.saveOrder(orderDto), HttpStatus.OK);
    }

    @PutMapping("/{orderId}")
    public ResponseEntity<OrderDto> updateOrder(@PathVariable Integer orderId, @RequestBody OrderDto orderDto) {
        return new ResponseEntity(orderService.updateOrder(orderId,orderDto),HttpStatus.OK);
    }

    @DeleteMapping("/{orderId}")
    public ResponseEntity<String> deleteOrder(@PathVariable Integer orderId) {
        return  new ResponseEntity(orderService.deleteOrder(orderId),HttpStatus.OK);
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderDto> getOrderDetialsById(@PathVariable Integer orderId) throws Exception {
        return new ResponseEntity<>(orderService.getOrderById(orderId), HttpStatus.OK);
    }
}