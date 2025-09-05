package com.product.service.impl;

import com.product.config.ProductNotFoundException;
import com.product.dto.ProductDto;
import com.product.model.Product;
import com.product.repo.ProductRepo;
import com.product.service.ProductService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductserviceImpl implements ProductService {

    @Autowired
    private ProductRepo prodRepo;

    @Override
    public List<ProductDto> getAllProducts() {

        List<ProductDto> productDtoList = new ArrayList<>();
        List<Product> prodList = prodRepo.findAll();

        prodList.stream().forEach( prod->{
            ProductDto prodDto = new ProductDto();

            BeanUtils.copyProperties(prod,prodDto);

            productDtoList.add(prodDto);
        });
        return productDtoList;
    }

    @Override
    public ProductDto getProductById(Integer id) throws ProductNotFoundException {

        Product prod = prodRepo.getReferenceById(id);
        if (null==prod.getId())
            throw new ProductNotFoundException("Product Not Found for given id : "+id);

        ProductDto prodDto = new ProductDto();

        BeanUtils.copyProperties(prod,prodDto);
        return prodDto;
    }

    @Override
    public ProductDto saveProduct(ProductDto productDto) {
        Product prod = new Product();
        BeanUtils.copyProperties(productDto,prod);
        prod = prodRepo.save(prod);
        BeanUtils.copyProperties(prod, productDto);

        return productDto;
    }

    @Override
    public String updateProduct(Integer id, ProductDto productDto) throws Exception {

        Product prod = prodRepo.findById(id).orElseThrow( ()-> new ProductNotFoundException("Product Not Found for given id : "+id));

        prod.setAvailable(productDto.getAvailable());

        if(productDto.getPrice()!=null)
            prod.setPrice(productDto.getPrice());

        if(productDto.getProductName()!=null)
            prod.setProductName(productDto.getProductName());

        //if(productDto.get)

        return "Product Updated successfully ";
    }

    @Override
    public String deleteProduct(Integer id) throws ProductNotFoundException {
        Product prod = prodRepo.findById(id).orElseThrow( ()-> new ProductNotFoundException("Product Not Found for given id : "+id));
        prodRepo.deleteById(id);
        return "Product deleted successfully!!";
    }
}