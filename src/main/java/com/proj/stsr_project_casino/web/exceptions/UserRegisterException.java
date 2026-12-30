package com.proj.stsr_project_casino.web.exceptions;

public class UserRegisterException extends RuntimeException {
    public UserRegisterException(String message) {
        super(message);
    }

    public UserRegisterException(String message, Exception e) {
        super(message, e);
    }
}
