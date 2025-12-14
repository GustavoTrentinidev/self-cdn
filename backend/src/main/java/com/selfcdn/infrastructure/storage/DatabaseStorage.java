package com.selfcdn.infrastructure.storage;

import com.selfcdn.domain.entity.Image;
import com.selfcdn.domain.entity.Storage;
import com.selfcdn.domain.valueobjects.ConnectionData;

public class DatabaseStorage implements Storage {
    @Override
    public void save(Image image) {
        // TODO: implementar
    }

    @Override
    public Image get(String oid) {
        return null;
    }

    @Override
    public void delete(String oid) {

    }

    @Override
    public void deleteAll() {

    }

    @Override
    public ConnectionData getConnectionData() {
        return null;
    }
}
