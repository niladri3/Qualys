package com.qualys.nac.exception;

import com.qualys.common.code.ErrorCode;
import org.slf4j.helpers.MessageFormatter;

public class NACIllegalArgumentsException extends IllegalArgumentException {
    static final long serialVersionUID = 1L;
    private ErrorCode errorCode;
    private Throwable cause;
    private Object[] messageParams;

    public NACIllegalArgumentsException(String message) {
        super(message);
    }

    public NACIllegalArgumentsException(String message, Throwable cause) {
        super(message, cause);
    }

    public NACIllegalArgumentsException(ErrorCode errorCode) {
        this.errorCode = errorCode;
    }

    public NACIllegalArgumentsException(ErrorCode errorCode, Object... messageParams) {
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
