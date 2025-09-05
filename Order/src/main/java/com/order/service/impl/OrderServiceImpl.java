package com.order.service.impl;

import com.order.dto.OrderDto;
import com.order.dto.ProductDto;
import com.order.model.Order;
import com.order.model.OrderProduct;
import com.order.model.Product;
import com.order.repository.OrderProductRepo;
import com.order.repository.OrderRepo;
import com.order.repository.ProductRepo;
import com.order.service.OrderService;
import com.order.utils.OrderStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.*;

@Service
public class OrderServiceImpl implements OrderService {

    private static final Logger log = LoggerFactory.getLogger(OrderServiceImpl.class);

    @Autowired
    private OrderRepo orderRepo;

    @Autowired
    private OrderProductRepo orderProductRepo;

    @Autowired
    private ProductRepo prodRepo;

    @Autowired
    private WebClient webClient;

    /*public OrderServiceImpl (OrderRepo orderRepo, OrderProductRepo orderProductRepo, ProductRepo prodRepo, WebClient.Builder webClientBuilder) {
        this.orderRepo = orderRepo;
        this.orderProductRepo = orderProductRepo;
        this.prodRepo = prodRepo;
        this.webClient = webClientBuilder.build();
    }*/

    @Override
    public OrderDto updateOrder(Integer orderId, OrderDto orderDto) {

        Order order = orderRepo.getReferenceById(orderId);
        order.setStatus(OrderStatus.valueOf(orderDto.getStatus()).name());
        order.setUpdateDate(new Date());

        order = orderRepo.save(order);

        BeanUtils.copyProperties(order,orderDto);
        return orderDto;
    }

    @Override
    public String deleteOrder(Integer orderId) {
        orderProductRepo.deleteByOrderId(orderId);
        orderRepo.deleteById(orderId);
        return "Order Deleted Successfully!!";
    }

    @Override
    public OrderDto saveOrder(OrderDto orderDto) throws Exception {

        Order order = new Order();

        order.setOrderDate(new Date());
        order.setOrderBy(orderDto.getOrderBy());
        order.setStatus(OrderStatus.ORDER_PLACED.name());
        order.setCustomerName(orderDto.getCustomerName());
        order.setTotal(orderDto.getTotalPrice());

        order = orderRepo.save(order);

        BeanUtils.copyProperties(order,orderDto);

        List<OrderProduct> orderProd = orderProductRepo.findByOrderId(order.getId());

        List<ProductDto> productDtoList = new ArrayList<>();
        orderProd.stream().forEach(it->{
            ProductDto prodDto = new ProductDto();
            prodDto.setOrderId(it.getOrderId());
            prodDto.setQuantity(it.getQuantity());
            prodDto.setProdId(it.getProductId());
            try {
                Product product = getProduct(it.getProductId());
                prodDto.setProductName(product.getProductName());
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            productDtoList.add(prodDto);
        });
        orderDto.setProductList(productDtoList);

        updateProductCount(order);
        return orderDto;
    }

    private void updateProductCount(Order order) throws Exception {

        OrderProduct orderProduct = orderProductRepo.findById(order.getId()).orElseThrow(()-> new Exception(""));

        String url = "http://localhost:8082/product";

        ProductDto productDto = new ProductDto();
        productDto.setQuantity(orderProduct.getQuantity());

        ResponseEntity response = webClient.post().uri(url).bodyValue(productDto)
                .retrieve().bodyToMono(ResponseEntity.class).block();

        log.info("Updated product count successfully!!" + response.getBody());
    }

    @Override
    public List<OrderDto> getAllOrders() {

        List<Order> orderList = orderRepo.findAll();

        return getOrderList(orderList);
    }

    @Override
    public List<OrderDto> getUserOrders(String emailId) {
        List<Order> userOrders = orderRepo.findByOrderBy(emailId);
        return getOrderList(userOrders);
    }

    @Override
    public OrderDto getOrderById(Integer orderId) throws Exception {

        Order order = orderRepo.findById(orderId).get();

        List<ProductDto> ordersProduct = fetchOrderProduct(orderId);

        OrderDto orderDto = new OrderDto();

        BeanUtils.copyProperties(order, orderDto);

        orderDto.setProductList(ordersProduct);

        return orderDto;
    }

    private List<OrderDto> getOrderList( List<Order> orderList) {
        List<OrderDto> orderDtoList = new ArrayList<>();

        if (!orderList.isEmpty()){
            orderList.stream().forEach(order-> {

                List<ProductDto> prodList = fetchOrderProduct(order.getId());

                OrderDto orderDto = new OrderDto();
                orderDto.setOrderBy(order.getOrderBy());
                orderDto.setProductList(prodList);
                orderDto.setStatus(order.getStatus());
                orderDto.setCustomerName(order.getCustomerName());
                orderDto.setTotalPrice(order.getTotal());
                orderDto.setOrderDate(order.getOrderDate());
                orderDto.setUpdateDate(order.getUpdateDate());

                orderDtoList.add(orderDto);
            });
        }
        return orderDtoList;
    }

    private List<ProductDto> fetchOrderProduct(Integer orderId) {
         List<OrderProduct> orderprodList = orderProductRepo.findByOrderId(orderId);
         List<ProductDto> prodList = new ArrayList<>();

         if(!orderprodList.isEmpty()){
             orderprodList.stream().forEach(item->{
                 Product product = null;
                 try {
                     product = getProduct(item.getProductId());
                 } catch (Exception e) {
                     throw new RuntimeException(e);
                 }
                ProductDto prod = new ProductDto();
                prod.setProductName(product.getProductName());
                prod.setQuantity(item.getQuantity());
                prod.setPrice(item.getPrice());
                prodList.add(prod);
            });
         }
         return prodList;
    }

    private Product getProduct(Integer prodId) throws Exception {
        String url = "http://localhost:8083/api/product";
        List<ProductDto> response = webClient.get().uri(url+"/"+prodId).retrieve()
                .bodyToFlux(ProductDto.class)
                .collectList()
                .block();
        return prodRepo.findById(prodId).orElseThrow(()->new NoSuchElementException("No Product found for given product Id!!"));
    }


}