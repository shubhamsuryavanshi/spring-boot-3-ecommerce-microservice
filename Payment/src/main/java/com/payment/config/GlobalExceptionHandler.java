package com.payment.config;

import com.payment.util.ErrorMessage;
import com.payment.util.PaymentNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.util.Date;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(value = {PaymentNotFoundException.class})
    @ResponseStatus(value = HttpStatus.NOT_FOUND)
    public ErrorMessage paymentNotFounException(PaymentNotFoundException ex, WebRequest req) {
        ErrorMessage errorMessage = new ErrorMessage();
        errorMessage.setMessage(ex.getMessage());
        errorMessage.setDate(new Date());
        errorMessage.setDescription("");
        errorMessage.setStatus(HttpStatus.NOT_FOUND);
        return  errorMessage;
    }
}
