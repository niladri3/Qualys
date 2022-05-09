package com.qualys.nac.exception;

import com.qualys.common.code.ErrorCode;
import org.slf4j.helpers.MessageFormatter;

public class NonRetriableException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    private ErrorCode errorCode;
    private Throwable cause;
    private Object[] messageParams;

    public NonRetriableException(String message) {
        super(message);
    }

    public NonRetriableException(String message, Throwable cause) {
        super(message, cause);
    }

    public NonRetriableException(ErrorCode errorCode) {
        this.errorCode = errorCode;
    }

    public NonRetriableException(ErrorCode errorCode, Object... messageParams) {
        this.errorCode = errorCode;
        this.messageParams = messageParams;
    }

    public String getMessage() {
        return (this.messageParams != null && null != errorCode) ? MessageFormatter.arrayFormat(this.errorCode.getMessage(), this.messageParams).getMessage() :
                null != errorCode ? errorCode.getMessage() : null;
    }

    public String getErrorCode() {
        return this.errorCode.getErrorCode();
    }

    public void setMessageParams(Object... messageParams) {
        this.messageParams = messageParams;
    }

    public Object[] getMessageParams() {
        return this.messageParams;
    }

    public Throwable getCause() {
        return this.cause;
    }

}
