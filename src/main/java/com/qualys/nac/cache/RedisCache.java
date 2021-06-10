package com.qualys.nac.cache;

import com.netflix.dyno.connectionpool.exception.DynoException;
import com.netflix.dyno.jedis.DynoJedisClient;
import com.netflix.dyno.jedis.DynoJedisPipeline;
import com.qualys.common.code.RedisErrorCode;
import com.qualys.common.exception.RedisException;
import lombok.extern.slf4j.Slf4j;
import redis.clients.jedis.Response;

import java.util.List;
import java.util.Map;
import java.util.Set;

@Slf4j
public class RedisCache implements Cache {

    private DynoJedisClient client = null;
    private String KEY_PREFIX;

    public RedisCache(String cachePrefix, DynoJedisClient dynoJedisClient) throws RedisException {
        client = dynoJedisClient;
        KEY_PREFIX = cachePrefix;
    }

    @Override
    public String get(String k) throws RedisException {
        if (k == null || k.isEmpty())
            return null;
        try {
            return client.get((KEY_PREFIX + k).trim());

        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    public List<String> mget(String... keys) throws RedisException {
        if (null == keys || keys.length < 0) {
            return null;
        }
        try {

            String[] prefixedKeys = new String[keys.length];
            for (int i = 0; i < keys.length; i++) {
                prefixedKeys[i] = (KEY_PREFIX + keys[i]).trim();
            }

            return client.mget(prefixedKeys);
        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public String set(String k, String v) throws RedisException {
        if (k == null || v == null || k.isEmpty())
            return null;
        try {
            return client.set((KEY_PREFIX + k).trim(), v);

        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }


    @Override
    public String setex(String k, String v, int seconds) throws RedisException {
        if (k == null || v == null || k.isEmpty())
            return null;
        try {
            return client.setex((KEY_PREFIX + k).trim(), seconds, v);

        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }

    @Override
    public String hmset(String k, Map<String, String> v) throws RedisException {
        if (k == null || v == null || k.isEmpty())
            return null;
        try {
            return client.hmset((KEY_PREFIX + k).trim(), v);

        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }

    @Override
    public Long hset(String k, String field, String value) throws RedisException {
        if (k == null || k.isEmpty() || field == null || field.isEmpty() || value == null)
            return null;
        try {
            return client.hset((KEY_PREFIX + k).trim(), field, value);

        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }

    @Override
    public Map<String, String> hgetall(String k) throws RedisException {
        if (k == null || k.isEmpty())
            return null;
        try {
            return client.hgetAll((KEY_PREFIX + k).trim());

        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    public void hdel(String partitionKey, String... fieldKeys) throws RedisException {
        if (partitionKey == null || partitionKey.isEmpty() || fieldKeys == null || fieldKeys.length <= 0)
            return;

        try {
            client.hdel((KEY_PREFIX + partitionKey).trim(), fieldKeys);
        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public String hget(String k, String f) throws RedisException {
        if (k == null || k.isEmpty() || f == null || f.isEmpty())
            return null;
        try {
            return client.hget((KEY_PREFIX + k).trim(), f);

        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public List<String> hmget(String k, String... fields) throws RedisException {
        if (k == null || k.isEmpty())
            return null;
        try {
            return client.hmget((KEY_PREFIX + k).trim(), fields);

        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public Long hincrBy(String k, String field, long value) throws RedisException {
        if (k == null || k.isEmpty() || null == field || field.isEmpty())
            return null;
        try {
            return client.hincrBy((KEY_PREFIX + k).trim(), field, value);
        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }

    @Override
    public Long sadd(String k, String... members) throws RedisException {
        if (k == null || k.isEmpty() || members.length <= 0)
            return null;
        try {

            return client.sadd((KEY_PREFIX + k).trim(), members);

        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }

    @Override
    public Long sreplace(String k, String... members) throws RedisException {
        if (k == null || k.isEmpty() || members.length <= 0)
            return null;
        try {
            DynoJedisPipeline pipeline = client.pipelined();
            Response<Long> delResponse = pipeline.del((KEY_PREFIX + k).trim());
            Response<Long> addResponse = pipeline.sadd((KEY_PREFIX + k).trim(), members);
            pipeline.sync();
            return addResponse.get();

        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }

    @Override
    public Boolean sismember(String k, String member) throws RedisException {
        if (k == null || k.isEmpty() || null == member)
            return null;
        try {
            return client.sismember((KEY_PREFIX + k).trim(), member);

        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public String srandmember(String k) throws RedisException {
        if (k == null || k.isEmpty())
            return null;
        try {
            return client.srandmember((KEY_PREFIX + k).trim());

        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public String spop(String k) throws RedisException {
        if (k == null || k.isEmpty())
            return null;
        try {
            return client.spop((KEY_PREFIX + k).trim());

        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public Long scard(String k) throws RedisException {
        if (k == null || k.isEmpty())
            return null;
        try {
            return client.scard((KEY_PREFIX + k).trim());

        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public Set<String> smembers(String k) throws RedisException {
        if (k == null || k.isEmpty())
            return null;
        try {
            return client.smembers((KEY_PREFIX + k).trim());

        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public Long srem(String k, String... members) throws RedisException {
        if (k == null || k.isEmpty()) {
            return null;
        }
        try {
            return client.srem((KEY_PREFIX + k).trim(), members);
        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.getInstance("4005", "RedisException occurred while " +
                    "removing the members from set."), e);
        }
    }

    @Override
    public Boolean exists(String k) throws RedisException {
        try {
            return client.exists((KEY_PREFIX + k).trim());
        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public Long del(String k) throws RedisException {
        if (k == null || k.isEmpty())
            return 0L;
        try {
            return client.del((KEY_PREFIX + k).trim());
        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }

    @Override
    public Long del(String... keys) throws RedisException {
        if (keys == null)
            return 0L;
        try {
            String[] prefixedKeys = new String[keys.length];
            for (int i = 0; i < keys.length; i++) {
                prefixedKeys[i] = (KEY_PREFIX + keys[i]).trim();
            }
            return client.del(prefixedKeys);
        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }

    @Override
    public void stop() {

        client.stopClient();
    }

    @Override
    public String getKeyPrefix() {

        return KEY_PREFIX;
    }

    @Override
    public Long expire(String k, int seconds) throws RedisException {
        if (k == null || k.isEmpty() || seconds < -1)
            return 0L;
        try {
            return client.expire((KEY_PREFIX + k).trim(), seconds);
        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }

    @Override
    public Long expireAt(String k, Long unixTime) throws RedisException {
        if (k == null || k.isEmpty() || unixTime <= 0L)
            return 0L;
        try {
            return client.expireAt((KEY_PREFIX + k).trim(), unixTime);
        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }

    @Override
    public Long rpush(String k, String... strings) {
        if (k == null || k.isEmpty() || strings.length <= 0)
            return null;
        try {
            return client.rpush((KEY_PREFIX + k).trim(), strings);

        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }

    @Override
    public Long lpush(String k, String... strings) {
        if (k == null || k.isEmpty() || strings.length <= 0)
            return null;
        try {
            return client.lpush((KEY_PREFIX + k).trim(), strings);

        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }


    @Override
    public String lpop(String k) {
        if (k == null || k.isEmpty())
            return null;
        try {
            return client.lpop((KEY_PREFIX + k).trim());

        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public List<String> lrange(String k, long start, long end) {
        if (k == null || k.isEmpty())
            return null;
        try {
            return client.lrange((KEY_PREFIX + k).trim(), start, end);

        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public Long lrem(String k, long count, String value) {
        if (k == null || k.isEmpty())
            return null;
        try {
            return client.lrem((KEY_PREFIX + k).trim(), count, value);

        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public Long llen(String k) throws RedisException {
        if (k == null || k.isEmpty())
            return null;
        try {
            return client.llen((KEY_PREFIX + k).trim());

        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public Long zadd(String k, Map<String, Double> scoreMembers) throws RedisException {
        if (k == null || k.isEmpty() || scoreMembers.size() <= 0)
            return null;
        try {
            return client.zadd((KEY_PREFIX + k).trim(), scoreMembers);

        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }

    @Override
    public Set<String> zrange(String k, long start, long end) throws RedisException {
        if (k == null || k.isEmpty())
            return null;
        try {
            return client.zrange((KEY_PREFIX + k).trim(), start, end);

        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }
}
