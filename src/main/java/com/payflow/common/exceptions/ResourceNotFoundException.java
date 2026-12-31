package com.payflow.common.exceptions;

import lombok.Getter;

@Getter
public class ResourceNotFoundException extends RuntimeException {
    private final String resourceName;
    private final Object identifier;

    public ResourceNotFoundException(String resourceName, Object identifier, String message) {
      super(message);
      this.resourceName = resourceName;
      this.identifier = identifier;
    }
}
