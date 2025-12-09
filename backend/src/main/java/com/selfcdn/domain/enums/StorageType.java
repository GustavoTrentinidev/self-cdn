package com.selfcdn.domain.enums;

public enum StorageType {
    DB(1),
    CLOUD(2),
    FILESYSTEM(3);

    private Integer type;

    StorageType(Integer type) {
        this.type = type;
    }

    public Integer getType() {
        return type;
    }

}
