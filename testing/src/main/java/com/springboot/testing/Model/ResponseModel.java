package com.springboot.testing.Model;

import lombok.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;


public class ResponseModel {
//    private HttpStatus httpStatus;
    private String status;
    private String message;
    private  Object data;

    public ResponseModel(){
    }

    public ResponseModel(String status, String message, Object data  ) {
        this.status = status;
        this.message = message;
        this.data = data;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    public static ResponseEntity<ResponseModel> SuccessResponse(String message,Object Data , HttpStatus httpStatus){
        ResponseModel responseModel =  new ResponseModel();
        responseModel.setStatus("SUCCESS");
        responseModel.setMessage(message);
        responseModel.setData(Data);
        return new ResponseEntity<>(responseModel,httpStatus);
    }
    public static ResponseEntity<ResponseModel> SuccessDeleteResponse(String message  , HttpStatus httpStatus){
        ResponseModel responseModel =  new ResponseModel();
        responseModel.setStatus("SUCCESS");
        responseModel.setMessage(message);
        return new ResponseEntity<>(responseModel,httpStatus);
    }

}
