package com.selfcdn.domain.entity;

import com.selfcdn.domain.valueobjects.ConnectionData;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StorageConfiguration {
    Integer cdStorageCfg;
    String idStorageCfg;
    ConnectionData connectionData;
}
