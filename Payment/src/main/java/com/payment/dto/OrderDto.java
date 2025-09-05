package com.payment.dto;

import java.util.Date;
import java.util.List;

public class OrderDto {

    String customerName;

    String orderBy;

    Double totalPrice;

    String status;

    List<ProductDto> productList;

    Date orderDate;

    Date updateDate;

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public void setOrderBy(String orderBy) {
        this.orderBy = orderBy;
    }

    public Double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<ProductDto> getProductList() {
        return productList;
    }

    public void setProductList(List<ProductDto> productList) {
        this.productList = productList;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
    }

    public Date getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }

    @Override
    public String toString() {
        return "OrderDto{" +
                "customerName='" + customerName + '\'' +
                ", orderBy='" + orderBy + '\'' +
                ", totalPrice=" + totalPrice +
                ", status='" + status + '\'' +
                ", productList=" + productList +
                ", orderDate=" + orderDate +
                ", updateDate=" + updateDate +
                '}';
    }
}
