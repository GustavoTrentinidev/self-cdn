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

    public static StorageType of(Integer type) {
        for (StorageType storageType : values()) {
            if (storageType.getType().equals(type)) {
                return storageType;
            }
        }
        return null;
    }
}
