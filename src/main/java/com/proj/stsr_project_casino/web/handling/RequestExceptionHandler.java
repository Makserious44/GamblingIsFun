package com.proj.stsr_project_casino.web.handling;

import com.proj.stsr_project_casino.web.exceptions.UserRegisterException;
import com.proj.stsr_project_casino.web.exceptions.UserSessionException;
import com.proj.stsr_project_casino.web.records.ErrorInfo;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class RequestExceptionHandler {
    @ResponseStatus(HttpStatus.CONFLICT)
    @ExceptionHandler(UserRegisterException.class)
    public ErrorInfo handleRegisterException(UserRegisterException e) {
        System.out.println("Register exception");
        e.printStackTrace();
        return new ErrorInfo(HttpStatus.CONFLICT.value(), e.getMessage());
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(UserSessionException.class)
    public ErrorInfo handleSessionException(UserSessionException e) {
        System.out.println("Session exception");
        e.printStackTrace();
        return new ErrorInfo(HttpStatus.NOT_FOUND.value(), e.getMessage());
    }

    @ResponseStatus(HttpStatus.EXPECTATION_FAILED)
    @ExceptionHandler(IllegalArgumentException.class)
    public ErrorInfo handleIllegalArgumentException(IllegalArgumentException e) {
        System.out.println("Illegal argument exception");
        e.printStackTrace();
        return new ErrorInfo(HttpStatus.EXPECTATION_FAILED.value(), e.getMessage());
    }
}
