package com.springboot.testing.Model;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

            @ExceptionHandler(CustomerException.class)
            public ResponseEntity<ResponseModel> resourceNotFoundHandler(CustomerException ex){
                 ResponseModel responseModel = new ResponseModel();
                 responseModel.setStatus("Failure");
                 responseModel.setMessage(ex.getMessage());
                 responseModel.setData(null);
                 return new ResponseEntity<>(responseModel, HttpStatus.NOT_FOUND);
            }
}
