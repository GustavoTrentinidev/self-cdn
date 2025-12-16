package com.selfcdn.infrastructure.cache;

import com.selfcdn.application.environment.EnvironmentDetails;
import com.selfcdn.domain.entity.CacheProvider;
import com.selfcdn.domain.entity.Image;

import com.selfcdn.domain.exception.CacheFileNotFoundException;
import com.selfcdn.domain.exception.CacheSavingException;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

// VAI SER INJETADO NO USE CASE VIA @RequiredArgsConstructor
@Component
@RequiredArgsConstructor
public class TempDirectoryCacheProvider implements CacheProvider {
    private final EnvironmentDetails environmentDetails;

    @Override
    public void save(Image image, String filePath) throws CacheSavingException {
        try {
            Path oldPath = new File(filePath).toPath();
            Path newPath = environmentDetails.resolve(image.getFileName());
            if (!oldPath.toString().equals(newPath.toString())) {
                Files.copy(oldPath, newPath, StandardCopyOption.REPLACE_EXISTING);
                Files.deleteIfExists(oldPath);
            }
            image.setFilePath(newPath.toString());
        } catch (IOException e) {
            throw new CacheSavingException(e);
        }
    }

    @Override
    public String get(Image image) throws CacheFileNotFoundException {
        Path imagePath = environmentDetails.resolve(image.getFileName());
        if (!Files.exists(imagePath)) {
            throw new CacheFileNotFoundException("File not found on cache: " + image.getOid());
        }
        return imagePath.toString();
    }
}
