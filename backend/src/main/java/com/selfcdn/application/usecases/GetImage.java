package com.selfcdn.application.usecases;

import com.selfcdn.application.gateways.ImagePersistence;
import com.selfcdn.domain.entity.CacheProvider;
import com.selfcdn.domain.entity.Image;
import com.selfcdn.domain.exception.CacheFileNotFoundException;
import com.selfcdn.domain.exception.ImageNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class GetImage {
    private final ImagePersistence imageRepository;
    private final CacheProvider cacheProvider;

    public String execute(String oid) {
        Image image = imageRepository.find(oid);

        if (image == null) {
            throw new ImageNotFoundException("Image with oid " + oid + " not found");
        }

        String imagePath = "";

        try {
           imagePath = cacheProvider.get(image);
        } catch (CacheFileNotFoundException e) {
            // TODO: download da storage
        }

        return imagePath;
    }
}
