package com.selfcdn.infrastructure.storage;

import com.selfcdn.domain.entity.Image;
import com.selfcdn.domain.entity.Storage;
import com.selfcdn.domain.exception.StorageSavingException;
import com.selfcdn.domain.valueobjects.ConnectionData;
import com.selfcdn.infrastructure.model.ImageModel;
import com.selfcdn.infrastructure.repository.ImageRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.io.*;

@RequiredArgsConstructor
@Component
public class DatabaseStorage implements Storage {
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

        try {
            ByteArrayOutputStream byteArrayOutputStream = getByteArrayOutputStream(file);

            imageModel.setFile(byteArrayOutputStream.toByteArray());
        } catch (IOException e) {
            throw new StorageSavingException(e);
        }

        imageRepository.save(imageModel);
    }

    @Override
    public Image get(String oid) {
        return null;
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
