package com.gestion_api.gestion_api.exception;

public class ParametreInvalideException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public ParametreInvalideException(String message) {
        super(message);
    }
}
