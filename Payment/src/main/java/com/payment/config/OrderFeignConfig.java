package com.payment.config;

import com.payment.dto.OrderDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(value = "ORDER-SERVICE", url = "http://localhost:8065/api/order")
public interface OrderFeignConfig {

    @GetMapping("/{orderId}")
    OrderDto getOrderDetialsById(@PathVariable Integer orderId);
}
