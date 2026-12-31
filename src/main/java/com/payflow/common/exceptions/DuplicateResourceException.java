package com.payflow.common.exceptions;

import lombok.Getter;

@Getter
public class DuplicateResourceException extends RuntimeException {
    private final String errorCode;

    public DuplicateResourceException(String errorCode, String message) {
        // Using the superclass(parent class) constructor to initialize common fields.
        super(message);
        this.errorCode = errorCode;
    }
}
