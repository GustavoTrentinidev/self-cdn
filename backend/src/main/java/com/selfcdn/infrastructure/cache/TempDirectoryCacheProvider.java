package com.selfcdn.infrastructure.cache;

import com.selfcdn.application.environment.EnvironmentDetails;
import com.selfcdn.domain.entity.CacheProvider;
import com.selfcdn.domain.entity.Image;

import com.selfcdn.domain.exception.CacheSavingException;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

// VAI SER INJETADO NO USE CASE VIA @RequiredArgsConstructor
@Component
@RequiredArgsConstructor
public class TempDirectoryCacheProvider implements CacheProvider {

    EnvironmentDetails environmentDetails;

    @Override
    public void save(Image image) throws CacheSavingException {
        try {
            Files.createTempFile(
                    environmentDetails.getTempDirectory(),
                    image.getOid(),
                    image.getExtension()
            );
        } catch (IOException e) {
            throw new CacheSavingException(e);
        }
    }

    @Override
    public String get(Image image) {
        Path imagePath = environmentDetails.resolve(image.getFileName());
        return imagePath.toString();
    }
}
