package com.co.tech.prot.web.exception;

import com.co.tech.prot.application.dto.ApiResponse;
import com.co.tech.prot.application.exception.CustomException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@Slf4j
@ControllerAdvice
public class ExceptionResponseHandler {
    @ExceptionHandler(CustomException.class)
    public ResponseEntity<ApiResponse<Object>> handleScanException(CustomException ex) {
        if(ex.getFullError() != null) log.error("Error: ", ex);
        ApiResponse<Object> response = ApiResponse.builder()
                .message(ex.getMessage())
                .data(null)
                .build();
        return ResponseEntity.status(ex.getHttpStatusCode()).body(response);
    }
}
