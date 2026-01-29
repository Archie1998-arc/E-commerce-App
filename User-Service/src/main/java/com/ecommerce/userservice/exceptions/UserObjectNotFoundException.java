package com.ecommerce.userservice.exceptions;

public class UserObjectNotFoundException extends RuntimeException{
    public UserObjectNotFoundException() {
        super();
    }

    public UserObjectNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public UserObjectNotFoundException(String message) {
        super(message);
    }

    public UserObjectNotFoundException(Throwable cause) {
        super(cause);
    }

}
