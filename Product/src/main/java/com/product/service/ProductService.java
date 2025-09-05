package com.product.service;

import com.product.config.ProductNotFoundException;
import com.product.dto.ProductDto;
import org.springframework.http.HttpStatusCode;

import java.util.List;

public interface ProductService {

    List<ProductDto> getAllProducts();

    ProductDto getProductById(Integer id) throws ProductNotFoundException;

    ProductDto saveProduct(ProductDto productDto);

    String updateProduct(Integer id, ProductDto productDto) throws Exception;

    String deleteProduct(Integer id) throws ProductNotFoundException;
}
