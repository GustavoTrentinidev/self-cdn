package com.selfcdn.domain.exception;

public class CacheSavingException extends Exception {
    public CacheSavingException(String message) {
        super(message);
    }
    public CacheSavingException(Exception e) {
        super(e);
    }
}
