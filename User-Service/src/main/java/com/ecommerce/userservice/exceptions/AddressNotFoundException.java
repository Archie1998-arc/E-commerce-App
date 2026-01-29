package com.ecommerce.userservice.exceptions;

public class AddressNotFoundException extends RuntimeException {

    public AddressNotFoundException() {
        super();
    }

    public AddressNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public AddressNotFoundException(String message) {
        super(message);
    }

    public AddressNotFoundException(Throwable cause) {
        super(cause);
    }
}
