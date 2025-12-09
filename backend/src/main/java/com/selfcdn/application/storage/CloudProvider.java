package com.selfcdn.application.storage;

public enum CloudProvider {
    AWS(1),
    AZURE(2);

    private Integer provider;

    CloudProvider(Integer provider) {
        this.provider = provider;
    }
}
