package com.selfcdn.infrastructure.repository;

import com.selfcdn.infrastructure.model.SystemSettingsModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface SystemSettingsRepository extends JpaRepository<SystemSettingsModel, Integer> {
    @Query("SELECT s FROM SystemSettingsModel s WHERE s.cdSystemSettings =  1")
    SystemSettingsModel getSystemSettings();
}
