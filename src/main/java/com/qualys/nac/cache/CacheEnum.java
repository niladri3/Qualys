package com.qualys.nac.cache;

// Cache implementations
public enum CacheEnum {
    LOCAL("local"), REMOTE("remote");
    String cache;

    CacheEnum(String cache) {
        this.cache = cache;
    }

    public String getCache() {
        return this.cache;
    }
}
