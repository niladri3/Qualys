package com.qualys.nac.exception;

import com.qualys.common.code.ErrorCode;
import org.slf4j.helpers.MessageFormatter;

public class NACIllegalArgumentException extends IllegalArgumentException {
    
    static final long serialVersionUID = 1L;
    private ErrorCode errorCode;
    private Throwable cause;
    private Object[] messageParams;

    public NACIllegalArgumentException(String message) {
        super(message);
    }

    public NACIllegalArgumentException(String message, Throwable cause) {
        super(message, cause);
    }

    public NACIllegalArgumentException(ErrorCode errorCode) {
        this.errorCode = errorCode;
    }

    public NACIllegalArgumentException(ErrorCode errorCode, Object... messageParams) {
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
