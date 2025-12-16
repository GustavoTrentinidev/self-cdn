package com.selfcdn.application.usecases;

import com.selfcdn.application.gateways.ImagePersistence;
import com.selfcdn.application.storage.StorageFactory;
import com.selfcdn.domain.entity.CacheProvider;
import com.selfcdn.domain.entity.Image;
import com.selfcdn.domain.entity.Storage;
import com.selfcdn.domain.enums.StorageType;
import com.selfcdn.domain.exception.CacheFileNotFoundException;
import com.selfcdn.domain.exception.CacheSavingException;
import com.selfcdn.domain.exception.ImageNotFoundException;
import com.selfcdn.domain.exception.StorageFileNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class GetImage {
    private final ImagePersistence imageRepository;
    private final CacheProvider cacheProvider;
    private final StorageFactory storageFactory;

    public String execute(String oid) throws StorageFileNotFoundException, CacheSavingException {
        Image image = imageRepository.find(oid);

        if (image == null) {
            throw new ImageNotFoundException("Image with oid " + oid + " not found");
        }

        String imagePath = "";

        Boolean lookupInStorage = false;

        try {
           imagePath = cacheProvider.get(image);
        } catch (CacheFileNotFoundException e) {
            lookupInStorage = true;
        }

        if (lookupInStorage) {
            // TODO: tirar o DB mockado depois
            Storage storage = storageFactory.getStorage(StorageType.DB, null, null);
            Image storedImage = storage.get(image.getOid());
            cacheProvider.save(storedImage, storedImage.getFilePath());
            imagePath = storedImage.getFilePath();
        }

        return imagePath;
    }
}
