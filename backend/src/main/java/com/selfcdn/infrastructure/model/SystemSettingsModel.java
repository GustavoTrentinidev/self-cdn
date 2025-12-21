package com.selfcdn.infrastructure.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "syssettings")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SystemSettingsModel {
    @Id
    @Column(name = "cdsyssettings")
    private Integer cdSystemSettings;

    @Column(name = "cdstoragecfg", nullable = false)
    private Integer cdStorageCfg;

    @Column(name = "cdcachecfg")
    private Integer cdCacheCfg;
}
