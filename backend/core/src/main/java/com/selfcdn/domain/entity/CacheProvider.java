package com.selfcdn.domain.entity;

import com.selfcdn.domain.exception.CacheFileNotFoundException;
import com.selfcdn.domain.exception.CacheSavingException;

public interface CacheProvider {
    void save(Image image, String filePath) throws CacheSavingException;
    String get(Image image) throws CacheFileNotFoundException;
}
