package com.pt79.crud_auth.exceptions;

public class CustomerNotFoundException extends RuntimeException {

    public CustomerNotFoundException(Long customerId) {
        super("Customer with ID " + customerId + " not found.");
    }

    public CustomerNotFoundException(String message) {
        super(message);
    }
}
