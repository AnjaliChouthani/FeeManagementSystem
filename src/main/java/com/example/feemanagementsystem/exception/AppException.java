package com.example.feemanagementsystem.exception;


import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Getter
@Setter
public class AppException extends RuntimeException{
    private String message;
    private HttpStatus httpStatus;
    private Object data;
    public AppException(String message,HttpStatus httpStatus){
          this(message,httpStatus,null);
    }
   public AppException(String message,HttpStatus httpStatus,Object data){
        this.message=message;
        this.httpStatus=httpStatus;
        this.data=data;
    }
}
