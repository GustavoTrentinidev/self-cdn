package com.selfcdn.domain.valueobjects;

import org.json.JSONObject; // nada ver usar no dominio

public abstract class ConnectionData {
    String provider;
    String secret_access_key;
    String access_key_id;
    String region;
    String folder;

    public ConnectionData(String provider, String secret_access_key, String access_key_id, String region, String folder) {
        this.provider = provider;
        this.secret_access_key = secret_access_key;
        this.access_key_id = access_key_id;
        this.region = region;
        this.folder = folder;
    }

    public String getJson() {
        JSONObject json = new JSONObject();
        json.put("provider", provider);
        json.put("secret_access_key", secret_access_key);
        json.put("access_key_id", access_key_id);
        json.put("region", region);
        json.put("folder", folder);
        return json.toString();
    }
}
