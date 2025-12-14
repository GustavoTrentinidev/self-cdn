package com.selfcdn.infrastructure.gateways;

import com.selfcdn.application.image.ImageDTO;
import com.selfcdn.domain.entity.Image;
import com.selfcdn.infrastructure.model.ImageModel;

public class ImageMapper {
    public static Image toEntity(ImageModel model) {
        if (model == null) {
            return null;
        }

        Image entity = new Image();
        entity.setCdImage(model.getCdImage());
        entity.setOid(model.getOid());
        entity.setExtension(model.getExtension());
        entity.setCdImageCfg(model.getCdImgStorageCfg());

        // ImageModel tem "file" (bytes) e o domínio tem "filePath".
        // Sem uma regra explícita, não dá para derivar filePath daqui.
        entity.setFilePath(null);
        return entity;
    }

    public static ImageModel toModel(Image entity) {
        if (entity == null) {
            return null;
        }

        return ImageModel.builder()
                .cdImage(entity.getCdImage())
                .oid(entity.getOid())
                .file(null) // domínio usa filePath; se quiser persistir bytes, defina regra aqui
                .extension(entity.getExtension())
                .cdImgStorageCfg(entity.getCdImageCfg())
                .dtCreated(null)
                .dtUpdated(null)
                .build();
    }
}
