package com.selfcdn.domain.entity;

import com.selfcdn.domain.valueobjects.ConnectionData;

public interface Storage {
    void save(Image image);
    Image get(String oid);
    void delete(String oid);
    void deleteAll();
    ConnectionData getConnectionData();
}
