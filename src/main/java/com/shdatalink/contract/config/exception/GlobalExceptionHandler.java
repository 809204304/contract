package com.shdatalink.contract.config.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import java.util.HashMap;
import java.util.Map;

/**
 * 全局异常处理器
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 处理动态验证异常
     */
    @ExceptionHandler(DynamicFieldValidationException.class)
    public ResponseEntity<Map<String, Object>> handleDynamicValidationException(DynamicFieldValidationException e) {
        Map<String, Object> response = new HashMap<>();
        response.put("code", HttpStatus.BAD_REQUEST.value());
        response.put("message", e.getMessage());
        response.put("errors", e.getErrorMessages());
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    /**
     * 处理业务异常
     */
    @ExceptionHandler(BizException.class)
    public ResponseEntity<Map<String, Object>> handleDynamicValidationException(BizException e) {
        Map<String, Object> response = new HashMap<>();
        response.put("code", HttpStatus.CONFLICT.value());
        response.put("message", e.getMessage());
        response.put("errors", e.getMessage());
        return new ResponseEntity<>(response, HttpStatus.CONFLICT);
    }
}
