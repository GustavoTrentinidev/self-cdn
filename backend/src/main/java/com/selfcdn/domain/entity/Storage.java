package com.selfcdn.domain.entity;

import com.selfcdn.domain.exception.StorageFileNotFoundException;
import com.selfcdn.domain.exception.StorageSavingException;
import com.selfcdn.domain.valueobjects.ConnectionData;

public interface Storage {
    void save(Image image) throws StorageSavingException;
    Image get(String oid) throws StorageFileNotFoundException;
    void delete(String oid);
    void deleteAll();
    ConnectionData getConnectionData();
}
