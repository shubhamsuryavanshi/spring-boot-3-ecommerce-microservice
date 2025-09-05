package com.order.service;

import com.order.dto.OrderDto;

import java.util.List;

public interface OrderService {
    OrderDto updateOrder(Integer orderId, OrderDto orderDto);

    String deleteOrder(Integer orderId);

    OrderDto saveOrder(OrderDto orderDto) throws Exception;

    List<OrderDto> getAllOrders();

    List<OrderDto> getUserOrders(String emailId);

    OrderDto getOrderById(Integer orderId) throws Exception;
}
