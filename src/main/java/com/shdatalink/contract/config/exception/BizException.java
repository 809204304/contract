package com.shdatalink.contract.config.exception;


public class BizException extends RuntimeException {

    /**
     * 错误码
     */
    private Integer code = 409;

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public BizException(String message) {
        super(message);
    }

    public BizException(int code, String message) {
        super(message);
        this.code = code;
    }
}
