package com.selfcdn.domain.entity;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class Image {
    Integer cdImage;
    String oid;
    String filePath;
    String extension;
    Integer cdImageCfg;

    public Image() {}

    public Image(String filePath, String extension, Integer cdImageCfg) {
        this.oid = UUID.randomUUID().toString().replace("-","");
        this.filePath = filePath;
        this.extension = extension;
        this.cdImageCfg = cdImageCfg;
    }

    public String getFileName() {
        return oid + extension;
    }

}
