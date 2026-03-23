package com.example.ejb.exception;


import javax.ejb.ApplicationException;

@ApplicationException(rollback = true)
public class NegocioException extends RuntimeException {

    public NegocioException(String message) {
        super(message);
    }
}