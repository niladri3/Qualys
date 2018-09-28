package com.qualys.nac.exception;

import com.qualys.common.code.ErrorCode;
import org.slf4j.helpers.MessageFormatter;

public class NACException extends RuntimeException {

    private static final long serialVersionUID = 1L;
    private ErrorCode errorCode;
    private Throwable cause;
    private Object[] messageParams;

    public NACException(String message) {
        super(message);
    }

    public NACException(String message, Throwable cause) {
        super(message, cause);
    }

    public NACException(ErrorCode errorCode) {
        this.errorCode = errorCode;
    }
    public NACException(ErrorCode errorCode, Object... messageParams) {
        this.errorCode = errorCode;
        this.messageParams = messageParams;
    }

    public String getMessage() {
        return this.messageParams != null ? MessageFormatter.arrayFormat(this.errorCode.getMessage(), this.messageParams).getMessage() : this.errorCode.getMessage();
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
