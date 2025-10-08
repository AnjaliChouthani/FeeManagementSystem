package com.example.feemanagementsystem.exception;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import com.example.feemanagementsystem.dto.response.ResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request) {
        ResponseDto responseDto = new ResponseDto();
        responseDto.setMessage("Validation failed");
        responseDto.setError(true);
        Map<String, Object> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            errors.put(error.getField(), error.getDefaultMessage());
        });
        responseDto.setMeta(errors);

        return new ResponseEntity<>(responseDto, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(AppException.class)
    public ResponseEntity<ResponseDto>handleException(AppException appException){
        ResponseDto responseDto=new ResponseDto();
        responseDto.setMessage(appException.getMessage());
        responseDto.setError(true);
        Map<String,Object> data=new HashMap<>();
        data.put("data",appException.getData());
        responseDto.setMeta(data);
        return new ResponseEntity<>(responseDto,appException.getHttpStatus());
    }
}
