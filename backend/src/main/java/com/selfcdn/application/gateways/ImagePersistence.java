package com.selfcdn.application.gateways;

import com.selfcdn.domain.entity.Image;

public interface ImagePersistence {
    void save(Image image);
    Image find(String oid);
}
