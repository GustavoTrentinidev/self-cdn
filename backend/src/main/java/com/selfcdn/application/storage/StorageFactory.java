package com.selfcdn.application.storage;

import com.selfcdn.domain.entity.Storage;
import com.selfcdn.domain.enums.StorageType;
import com.selfcdn.domain.valueobjects.ConnectionData;

import com.selfcdn.infrastructure.storage.AwsStorage;
import com.selfcdn.infrastructure.storage.DatabaseStorage;

// TODO: tem como melhorar essa factory aqui fazendo o Spring injetar as dependencias
public class StorageFactory {
    public static Storage getStorage(StorageType storageType, CloudProvider provider, ConnectionData connectionData) {
        if (storageType == StorageType.DB) {
            return new DatabaseStorage();
        }

        if (storageType == StorageType.FILESYSTEM) {
            throw new IllegalArgumentException(storageType.name() + "not supported yet");
        }

        if (provider == CloudProvider.AWS) {
            return new AwsStorage();
        }

        if (provider == CloudProvider.AZURE) {
            throw new IllegalArgumentException(provider.name() + "not supported yet");
        }

        throw new IllegalArgumentException("Provider not supported");
    }
}
