package com.qualys.nac.exception;

public class NACException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public NACException(String message) {
        super(message);
    }

    public NACException(String message, Throwable cause) {
        super(message, cause);
    }
}
