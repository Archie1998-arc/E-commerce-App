package com.ecommerce.userservice.exceptions;

public class VerificationTokenNotFoundException extends RuntimeException {

    public VerificationTokenNotFoundException() {
        super();
    }

    public VerificationTokenNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public VerificationTokenNotFoundException(String message) {
        super(message);
    }

    public VerificationTokenNotFoundException(Throwable cause) {
        super(cause);
    }

}
