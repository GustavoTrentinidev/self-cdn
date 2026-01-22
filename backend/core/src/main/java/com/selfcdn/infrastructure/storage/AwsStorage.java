package com.selfcdn.infrastructure.storage;

import com.selfcdn.domain.entity.Image;
import com.selfcdn.domain.entity.Storage;
import com.selfcdn.domain.exception.StorageSavingException;
import com.selfcdn.domain.valueobjects.ConnectionData;
import org.springframework.stereotype.Component;

@Component
public class AwsStorage implements Storage {
    @Override
    public void save(Image image) throws StorageSavingException {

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
