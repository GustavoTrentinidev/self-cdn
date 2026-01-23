package com.selfcdn.domain.entity;

import com.selfcdn.domain.enums.StorageType;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ImageCfg {
    Integer cdImageCfg;
    Integer cdStorageCfg;
    StorageType storageType;
}
