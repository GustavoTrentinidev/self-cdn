package com.selfcdn.infrastructure.storage;

import com.selfcdn.application.environment.EnvironmentDetails;
import com.selfcdn.domain.entity.Image;
import com.selfcdn.domain.entity.Storage;
import com.selfcdn.domain.exception.StorageFileNotFoundException;
import com.selfcdn.domain.exception.StorageSavingException;
import com.selfcdn.domain.valueobjects.ConnectionData;
import com.selfcdn.infrastructure.gateways.ImageMapper;
import com.selfcdn.infrastructure.model.ImageModel;
import com.selfcdn.infrastructure.repository.ImageRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

@RequiredArgsConstructor
@Component
public class DatabaseStorage implements Storage {
    private final EnvironmentDetails environmentDetails;
    private final ImageRepository imageRepository;

    private ByteArrayOutputStream getByteArrayOutputStream(File file) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] buffer = new byte[1024];
        int length;
        try (InputStream inputStream = new FileInputStream(file)) {
            while ((length = inputStream.read(buffer)) > 0) {
                byteArrayOutputStream.write(buffer, 0, length);
            }
        }
        return byteArrayOutputStream;
    }

    @Override
    public void save(Image image) throws StorageSavingException {
        File file = new File(image.getFilePath());

        // poderia utilizar o gateway aqui também, mas não sei se faz sentido
        ImageModel imageModel = imageRepository.findByOid(image.getOid());

        try (ByteArrayOutputStream byteArrayOutputStream = getByteArrayOutputStream(file)) {
            imageModel.setFile(byteArrayOutputStream.toByteArray());
            imageRepository.save(imageModel);
        } catch (IOException e) {
            throw new StorageSavingException(e);
        }

    }

    @Override
    public Image get(String oid) throws StorageFileNotFoundException {
        ImageModel imageModel = imageRepository.findByOid(oid);

        if (imageModel == null) {
            throw new StorageFileNotFoundException("File not found on storage: " + oid);
        }

        Image image = ImageMapper.toEntity(imageModel);

        Path outputStream = environmentDetails.resolve(image.getFileName());

        try {
            Files.write(
                    outputStream,
                    imageModel.getFile()
            );
        } catch (IOException e) {
            throw new StorageFileNotFoundException(e);
        }

        image.setFilePath(outputStream.toString());

        return image;
    }

    @Override
    public void delete(String oid) {

    }

    @Override
    public void deleteAll() {

    }

    @Override
    public ConnectionData getConnectionData() {
        return null;
    }
}
