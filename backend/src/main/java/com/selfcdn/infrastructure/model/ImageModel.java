package com.selfcdn.infrastructure.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "images")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ImageModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cdimage")
    private Long cdImage;

    @Column(name = "oid", nullable = false)
    private String oid;

    @Column(name = "file")
    private byte[] file;

    @Column(name = "extension", nullable = false)
    private String extension;

    @Column(name = "cdimgstoragecfg", nullable = false)
    private Long cdImgStorageCfg;

    @Column(name = "dtcreated", nullable = false)
    private LocalDateTime dtCreated;

    @Column(name = "dtupdated", nullable = false)
    private LocalDateTime dtUpdated;
}
