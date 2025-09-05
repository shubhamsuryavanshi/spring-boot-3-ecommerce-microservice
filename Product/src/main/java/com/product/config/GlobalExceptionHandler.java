package com.product.config;

import com.product.util.ErrorMessage;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.util.Date;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(value = {ProductNotFoundException.class})
    @ResponseStatus(value = HttpStatus.NOT_FOUND)
    public ErrorMessage productnotFoundException(ProductNotFoundException ex, WebRequest request){
        ErrorMessage errorMessage = new ErrorMessage();
        errorMessage.setDate(new Date());
        errorMessage.setDescription("Product not found for given ID.");
        errorMessage.setStatus(HttpStatus.NOT_FOUND);
        errorMessage.setMessage(ex.getMessage());
        return errorMessage;
    }

    @ExceptionHandler(value = {Exception.class})
    @ResponseStatus(value = HttpStatus.BAD_REQUEST)
    public ErrorMessage exceptionHandle(Exception ex , WebRequest req) {
        ErrorMessage errorMessage = new ErrorMessage();
        errorMessage.setDate(new Date());
        errorMessage.setDescription("Exception occured!!");
        errorMessage.setStatus(HttpStatus.NOT_FOUND);
        errorMessage.setMessage(ex.getMessage());
        return errorMessage;
    }
}