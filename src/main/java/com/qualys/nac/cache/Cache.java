package com.qualys.nac.cache;

import com.qualys.common.exception.RedisException;

import java.util.List;
import java.util.Map;
import java.util.Set;

public interface Cache {

    String set(String k, String v) throws RedisException;

    String setex(String k, String v, int seconds) throws RedisException;

    String get(String k) throws RedisException;

    List<String> mget(String... k) throws RedisException;

    String hmset(String k, Map<String, String> v) throws RedisException;

    Long hset(String k, String field, String value) throws RedisException;

    Map<String, String> hgetall(String k) throws RedisException;

    void hdel(String partitionKey, String... fieldKeys) throws RedisException;

    String hget(String k, String f) throws RedisException;

    List<String> hmget(String k, String... fields) throws RedisException;

    Long hincrBy(String k, String field, long value) throws RedisException;

    Long sadd(String k, String... members) throws RedisException;

    Long sreplace(String k, String... members) throws RedisException;

    Set<String> smembers(String k) throws RedisException;

    Long srem(String k, String... members) throws RedisException;

    String spop(String k) throws RedisException;

    Long scard(String k) throws RedisException;

    Boolean sismember(String k, String member) throws RedisException;

    String srandmember(String k) throws RedisException;

    Boolean exists(String k) throws RedisException;

    Long del(String... keys) throws RedisException;

    Long del(String k) throws RedisException;

    void stop();

    String getKeyPrefix();

    Long expire(String k, int seconds) throws RedisException;

    Long expireAt(String k, Long unixTime) throws RedisException;

    Long rpush(String k, String... strings) throws RedisException;

    Long lpush(String k, String... strings) throws RedisException;

    String lpop(String k) throws RedisException;

    List<String> lrange(String k, long start, long end) throws RedisException;

    Long lrem(String k, long count, String value) throws RedisException;

    Long llen(String k) throws RedisException;

    Long zadd(String k, Map<String, Double> scoreMembers) throws RedisException;

    Set<String> zrange(String k, long start, long end) throws RedisException;
}
