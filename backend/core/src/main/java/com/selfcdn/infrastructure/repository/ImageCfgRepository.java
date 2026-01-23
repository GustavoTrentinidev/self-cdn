package com.selfcdn.infrastructure.repository;

import com.selfcdn.infrastructure.model.ImageCfgModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ImageCfgRepository extends JpaRepository<ImageCfgModel, Integer> {
}
