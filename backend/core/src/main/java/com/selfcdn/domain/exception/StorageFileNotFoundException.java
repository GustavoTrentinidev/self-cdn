package com.selfcdn.domain.exception;

public class StorageFileNotFoundException extends Exception {
    public StorageFileNotFoundException(Exception e) {
        super(e);
    }
    public StorageFileNotFoundException(String message) {
        super(message);
    }
}
