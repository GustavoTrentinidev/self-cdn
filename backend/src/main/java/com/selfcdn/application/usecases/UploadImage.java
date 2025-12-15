package com.selfcdn.application.usecases;

import com.selfcdn.application.gateways.ImagePersistence;
import com.selfcdn.application.image.ImageDTO;
import com.selfcdn.application.storage.StorageFactory;
import com.selfcdn.domain.entity.CacheProvider;
import com.selfcdn.domain.entity.Image;
import com.selfcdn.domain.entity.Storage;
import com.selfcdn.domain.enums.StorageType;
import com.selfcdn.domain.exception.CacheSavingException;
import com.selfcdn.domain.exception.StorageSavingException;
import com.selfcdn.infrastructure.repository.ImageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class UploadImage {
    private final ImagePersistence imageRepository;
    private final CacheProvider cacheProvider;
    private final StorageFactory storageFactory;

    /**
     * Uploads an image and returns its oid, which is used to in image get requests
     * @param imageDTO image data transfer object
     * @return Image oid
     */
    public String execute(ImageDTO imageDTO) throws CacheSavingException {
        if (imageDTO.getCdStorageConfig() == null) {
            // TODO: criar image cfg usando o cdStorageConfig
        }

        Image image = new Image(imageDTO.getFilePath(), imageDTO.getExtension(), -1); // <- -1 temporario

        imageRepository.save(image);

        cacheProvider.save(image, imageDTO.getFilePath());

        // TODO: esse storage type e os outros dados tem que vir da ImageCfg que deve ser criada antes da Image
        Storage storage = storageFactory.getStorage(StorageType.DB, null, null);

        // TODO: implementar save do DB
        try {
            storage.save(image);
        } catch (StorageSavingException e) {
            // TODO: implementar ROLLBACK
        }

        return image.getOid();
    }

}
