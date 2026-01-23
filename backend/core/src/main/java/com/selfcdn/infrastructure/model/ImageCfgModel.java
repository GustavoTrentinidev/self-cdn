package com.selfcdn.infrastructure.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "imgstoragecfg")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ImageCfgModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cdimgstoragecfg")
    private Integer cdImageCfg;

    @Column(name = "storagetype", nullable = false)
    private Integer storageType;

    @Column(name = "cdstoragecfg", nullable = false)
    private Integer cdStorageCfg;
}
