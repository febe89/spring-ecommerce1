package com.ecommerce.project.exception;

public class ResourceNotFoundException extends RuntimeException {
    String resourceName;
    String field;
    String fieldName;
    Long fieldId;

    public ResourceNotFoundException() {
    }


    public ResourceNotFoundException(String fieldName, String field, String resourceName) {
        super(String.format("%s not found %s: %s", resourceName, field, fieldName));
        this.fieldName = fieldName;
        this.field = field;
        this.resourceName = resourceName;
    }

    public ResourceNotFoundException(Long fieldId, String field, String resourceName) {
        super(String.format("%s not found %s: %d", resourceName, field, fieldId));

        this.fieldId = fieldId;
        this.field = field;
        this.resourceName = resourceName;
    }
}
