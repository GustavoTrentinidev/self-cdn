package com.selfcdn.application.storage;

import com.selfcdn.domain.entity.Storage;
import com.selfcdn.domain.enums.StorageType;
import com.selfcdn.domain.valueobjects.ConnectionData;

import com.selfcdn.infrastructure.storage.AwsStorage;
import com.selfcdn.infrastructure.storage.DatabaseStorage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

// TODO: tem como melhorar essa factory aqui fazendo o Spring injetar as dependencias
@Component
@RequiredArgsConstructor
public class StorageFactory {
    private final DatabaseStorage databaseStorage;
    private final AwsStorage awsStorage;

    public Storage getStorage(StorageType storageType, CloudProvider provider, ConnectionData connectionData) {
        if (storageType == StorageType.DB) {
            return databaseStorage;
        }

        if (storageType == StorageType.FILESYSTEM) {
            throw new IllegalArgumentException(storageType.name() + "not supported yet");
        }

        if (provider == CloudProvider.AWS) {
            return awsStorage;
        }

        if (provider == CloudProvider.AZURE) {
            throw new IllegalArgumentException(provider.name() + "not supported yet");
        }

        throw new IllegalArgumentException("Provider not supported");
    }
}
