package com.selfcdn.application.usecases;

import com.selfcdn.application.gateways.ImagePersistence;
import com.selfcdn.application.gateways.SystemInfo;
import com.selfcdn.application.image.ImageDTO;
import com.selfcdn.application.storage.StorageFactory;
import com.selfcdn.domain.entity.CacheProvider;
import com.selfcdn.domain.entity.Image;
import com.selfcdn.domain.entity.ImageCfg;
import com.selfcdn.domain.entity.Storage;
import com.selfcdn.domain.enums.StorageType;
import com.selfcdn.domain.exception.CacheSavingException;
import com.selfcdn.domain.exception.StorageSavingException;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Component
public class UploadImage {
    private final ImagePersistence imageRepository;
    private final SystemInfo systemInfo;
    private final CacheProvider cacheProvider;
    private final StorageFactory storageFactory;

    /**
     * Uploads an image and returns its oid, which is used to in image get requests
     * @param imageDTO image data transfer object
     * @return Image oid
     */
    @Transactional
    public String execute(ImageDTO imageDTO) throws CacheSavingException {
        ImageCfg imageCfg = createImageCfg();

        Image image = new Image(imageDTO.getFilePath(), imageDTO.getExtension(), imageCfg.getCdImageCfg());

        imageRepository.save(image);

        cacheProvider.save(image, imageDTO.getFilePath());

        // TODO: esse storage type e os outros dados tem que vir da ImageCfg que deve ser criada antes da Image
        // Storage storage = storageFactory.getStorage(imageCfg.getStorageType(), null, null);
        Storage storage = storageFactory.getStorage(StorageType.DB, null, null);

        try {
            storage.save(image);
        } catch (StorageSavingException e) {
            throw new RuntimeException(); // Por conta do @Transactional faz rollback, mas poderia ter uma exception especifica
        }

        return image.getOid();
    }

    private ImageCfg createImageCfg() {
        return this.imageRepository.createImageCfg(systemInfo.getSystemSettings());
    }

}
