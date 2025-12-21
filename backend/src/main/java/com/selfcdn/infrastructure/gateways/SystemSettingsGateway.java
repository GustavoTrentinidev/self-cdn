package com.selfcdn.infrastructure.gateways;

import com.selfcdn.domain.entity.SystemSettings;

import com.selfcdn.infrastructure.model.SystemSettingsModel;
import com.selfcdn.infrastructure.repository.SystemSettingsRepository;

import com.selfcdn.application.gateways.SystemInfo;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class SystemSettingsGateway implements SystemInfo {
    private final SystemSettingsRepository systemSettingsRepository;

    @Override
    public SystemSettings getSystemSettings() {
        SystemSettingsModel systemSettingsModel = systemSettingsRepository.getSystemSettings();

        SystemSettings settings = new SystemSettings();
        settings.setCdSystemSettings(systemSettingsModel.getCdSystemSettings());
        settings.setCdStorageCfg(systemSettingsModel.getCdStorageCfg());
        settings.setCdCacheCfg(systemSettingsModel.getCdCacheCfg());

        return settings;
    }
}
