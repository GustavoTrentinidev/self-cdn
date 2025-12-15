package com.selfcdn.domain.exception;

public class StorageSavingException extends Exception {
    public StorageSavingException(Exception e) {
        super(e);
    }
    public StorageSavingException(String message) {
        super(message);
    }
}
