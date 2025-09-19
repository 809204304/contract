package com.shdatalink.contract.config.exception;

import java.util.List;

/**
 * 动态自动验证异常，用于封装验证失败信息
 */
public class DynamicFieldValidationException extends RuntimeException {
    private final List<String> errorMessages;

    public DynamicFieldValidationException(String message, List<String> errorMessages) {
        super(message);
        this.errorMessages = errorMessages;
    }

    // 获取所有错误信息
    public List<String> getErrorMessages() {
        return errorMessages;
    }
}
