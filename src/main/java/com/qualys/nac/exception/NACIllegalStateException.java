package com.qualys.nac.exception;

public class NACIllegalStateException extends IllegalStateException {
    static final long serialVersionUID = 1L;

    public NACIllegalStateException(String message) {
        super(message);
    }

    public NACIllegalStateException(String message, Throwable cause) {
        super(message, cause);
    }
}
