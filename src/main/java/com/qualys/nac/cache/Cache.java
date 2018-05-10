package com.qualys.nac.cache;

import com.qualys.common.exception.RedisException;

import java.util.List;
import java.util.Map;

public interface Cache {

    String set(String k, String v) throws RedisException;

    String setex(String k, String v, int seconds) throws RedisException;

    String get(String k) throws RedisException;

    String hmset(String k, Map<String, String> v) throws RedisException;

    Map<String, String> hgetall(String k) throws RedisException;

    String hget(String k, String f) throws RedisException;

    List<String> hmget(String k, String ... fields) throws RedisException;

    Boolean exists(String k) throws RedisException;

    void delete(String k) throws RedisException;

    void stop();

    String getKeyPrefix();
}
