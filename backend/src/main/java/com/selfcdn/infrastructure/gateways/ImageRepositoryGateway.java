package com.selfcdn.infrastructure.gateways;

import com.selfcdn.application.gateways.ImagePersistence;
import com.selfcdn.domain.entity.Image;
import com.selfcdn.infrastructure.model.ImageModel;
import com.selfcdn.infrastructure.repository.ImageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ImageRepositoryGateway implements ImagePersistence {
    private final ImageRepository imageRepository;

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
}
