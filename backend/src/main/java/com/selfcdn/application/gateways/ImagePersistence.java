package com.selfcdn.application.gateways;

import com.selfcdn.domain.entity.Image;
import com.selfcdn.domain.entity.ImageCfg;
import com.selfcdn.domain.entity.SystemSettings;

public interface ImagePersistence {
    void save(Image image);
    Image find(String oid);
    ImageCfg createImageCfg(SystemSettings systemSettings);
}