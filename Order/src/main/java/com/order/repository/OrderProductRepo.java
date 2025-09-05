package com.order.repository;

import com.order.model.OrderProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderProductRepo extends JpaRepository<OrderProduct, Integer> {
    List<OrderProduct> findByOrderId(Integer orderId);

    void deleteByOrderId(Integer orderId);
}
