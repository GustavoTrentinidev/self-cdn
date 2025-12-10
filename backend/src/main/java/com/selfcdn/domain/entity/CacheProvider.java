package com.selfcdn.domain.entity;

import com.selfcdn.domain.exception.CacheSavingException;

public interface CacheProvider {
    void save(Image image) throws CacheSavingException;
    String get(Image image);
}
