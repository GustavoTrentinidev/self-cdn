package com.selfcdn.infrastructure.repository;

import com.selfcdn.infrastructure.model.ImageModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ImageRepository extends JpaRepository<ImageModel, Integer> {

}
