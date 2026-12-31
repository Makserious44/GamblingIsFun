package com.proj.stsr_project_casino.web.handling;

import com.proj.stsr_project_casino.web.exceptions.PlayException;
import com.proj.stsr_project_casino.web.exceptions.UserRegisterException;
import com.proj.stsr_project_casino.web.exceptions.UserSessionException;
import com.proj.stsr_project_casino.web.records.ErrorDTO;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class RequestExceptionHandler {
    @ResponseStatus(HttpStatus.CONFLICT)
    @ExceptionHandler(UserRegisterException.class)
    public ErrorDTO handleRegisterException(UserRegisterException e) {
        System.out.println("Register exception: " + e.getMessage());
        e.printStackTrace();
        return new ErrorDTO(HttpStatus.CONFLICT.value(), e.getMessage());
    }

    @ResponseStatus(HttpStatus.REQUEST_TIMEOUT)
    @ExceptionHandler(UserSessionException.class)
    public ErrorDTO handleSessionException(UserSessionException e) {
        System.out.println("Session exception: " + e.getMessage());
        return new ErrorDTO(HttpStatus.REQUEST_TIMEOUT.value(), e.getMessage());
    }

    @ResponseStatus(HttpStatus.EXPECTATION_FAILED)
    @ExceptionHandler(IllegalArgumentException.class)
    public ErrorDTO handleIllegalArgumentException(IllegalArgumentException e) {
        System.out.println("Illegal argument exception: " + e.getMessage());
        e.printStackTrace();
        return new ErrorDTO(HttpStatus.EXPECTATION_FAILED.value(), e.getMessage());
    }

    @ResponseStatus(HttpStatus.EXPECTATION_FAILED)
    @ExceptionHandler(PlayException.class)
    public ErrorDTO handlePlayException(PlayException e) {
        System.out.println("Play exception: " + e.getMessage());
        e.printStackTrace();
        return new ErrorDTO(HttpStatus.EXPECTATION_FAILED.value(), e.getMessage());
    }
}
