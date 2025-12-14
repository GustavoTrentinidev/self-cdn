package com.selfcdn.application.image;

import lombok.Data;

import java.io.File;

@Data
public class ImageDTO {
    String filePath;
    String extension;
    Integer cdStorageConfig;
}
