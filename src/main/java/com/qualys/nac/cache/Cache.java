package com.qualys.nac.cache;

import com.qualys.common.exception.RedisException;

public interface Cache<K, V> {

    public boolean put(K k, V v) throws RedisException;

    public boolean put(Object k, Object v, int seconds) throws RedisException;

    public V get(K k) throws RedisException;

    public boolean exists(Object k) throws RedisException;

    public void delete(K k) throws RedisException;

    public void stop();

    public String getKeyPrefix();
}
