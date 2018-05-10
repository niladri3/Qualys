package com.qualys.nac.cache;

import com.qualys.common.exception.RedisException;

import java.util.List;
import java.util.Map;

public interface Cache<K, V> {

    public String set(String k, String v) throws RedisException;

    public Boolean set(K k, V v) throws RedisException;

    public String setex(String k, String v, int seconds) throws RedisException;

    public Boolean setex(K k, V v, int seconds) throws RedisException;

    public V get(K k) throws RedisException;

    public String get(String k) throws RedisException;

    public String hmset(String k, Map<String, String> v) throws RedisException;

    public Map<String, String> hgetall(String k) throws RedisException;

    public String hget(String k, String f) throws RedisException;

    public List<String> hmget(String k, String ... fields) throws RedisException;

    public Boolean exists(Object k) throws RedisException;

    public void delete(K k) throws RedisException;

    public void stop();

    public String getKeyPrefix();
}
