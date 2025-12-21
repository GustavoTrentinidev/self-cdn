package com.selfcdn.infrastructure.gateways;

import com.selfcdn.application.gateways.ImagePersistence;
import com.selfcdn.domain.entity.Image;
import com.selfcdn.domain.entity.ImageCfg;
import com.selfcdn.domain.entity.SystemSettings;
import com.selfcdn.domain.enums.StorageType;
import com.selfcdn.infrastructure.model.ImageCfgModel;
import com.selfcdn.infrastructure.model.ImageModel;
import com.selfcdn.infrastructure.repository.ImageCfgRepository;
import com.selfcdn.infrastructure.repository.ImageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ImageRepositoryGateway implements ImagePersistence {
    private final ImageRepository imageRepository;
    private final ImageCfgRepository imageCfgRepository;

    @Override
    public void save(Image image) {
        ImageModel model = ImageMapper.toModel(image);
        imageRepository.save(model);
    }

    @Override
    public Image find(String oid) {
        ImageModel model = imageRepository.findByOid(oid);
        return ImageMapper.toEntity(model);
    }

    @Override
    public ImageCfg createImageCfg(SystemSettings systemSettings) {
        ImageCfgModel imageCfg = new ImageCfgModel();
        imageCfg.setCdStorageCfg(systemSettings.getCdStorageCfg());
        imageCfg.setStorageType(StorageType.DB.getType()); // <- TODO: fixo DB
        imageCfg = imageCfgRepository.save(imageCfg);

        ImageCfg domainImageCfg = new ImageCfg();
        domainImageCfg.setCdImageCfg(imageCfg.getCdImageCfg());
        domainImageCfg.setStorageType(StorageType.of(imageCfg.getStorageType()));
        domainImageCfg.setCdStorageCfg(imageCfg.getCdStorageCfg());
        return domainImageCfg;
    }
}
