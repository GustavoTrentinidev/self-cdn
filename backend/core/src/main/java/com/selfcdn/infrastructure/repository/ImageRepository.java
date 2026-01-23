package com.selfcdn.infrastructure.repository;

import com.selfcdn.infrastructure.model.ImageModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ImageRepository extends JpaRepository<ImageModel, Integer> {
    public ImageModel findByOid(String oid);
}
