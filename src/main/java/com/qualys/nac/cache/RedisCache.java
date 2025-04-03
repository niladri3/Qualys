package com.qualys.nac.cache;

import com.qualys.common.code.RedisErrorCode;
import com.qualys.common.exception.RedisException;
import com.qualys.platform.client.commands.Command;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Map;
import java.util.Set;

@Slf4j
public class RedisCache implements Cache {

    private Command command;
    private String KEY_PREFIX;


    public RedisCache(String cachePrefix, Command command) throws RedisException {
        this.command = command;
        KEY_PREFIX = cachePrefix;
    }

    @Override
    public String get(String k) throws RedisException {
        if (k == null || k.isEmpty())
            return null;
        try {
            return command.get((KEY_PREFIX + k).trim());

        } catch (Exception e) {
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

            return command.mget(prefixedKeys);
        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public String set(String k, String v) throws RedisException {
        if (k == null || v == null || k.isEmpty())
            return null;
        try {
            return command.set((KEY_PREFIX + k).trim(), v);

        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }


    @Override
    public String setex(String k, String v, int seconds) throws RedisException {
        if (k == null || v == null || k.isEmpty())
            return null;
        try {
            return command.setex((KEY_PREFIX + k).trim(), seconds, v);

        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }

    @Override
    public String hmset(String k, Map<String, String> v) throws RedisException {
        if (k == null || v == null || k.isEmpty())
            return null;
        try {
            return command.hmset((KEY_PREFIX + k).trim(), v);

        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }

    @Override
    public Long hset(String k, String field, String value) throws RedisException {
        if (k == null || k.isEmpty() || field == null || field.isEmpty() || value == null)
            return null;
        try {
            return command.hset((KEY_PREFIX + k).trim(), field, value);

        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }

    @Override
    public Map<String, String> hgetall(String k) throws RedisException {
        if (k == null || k.isEmpty())
            return null;
        try {
            return command.hgetAll((KEY_PREFIX + k).trim());

        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    public void hdel(String partitionKey, String... fieldKeys) throws RedisException {
        if (partitionKey == null || partitionKey.isEmpty() || fieldKeys == null || fieldKeys.length <= 0)
            return;

        try {
            command.hdel((KEY_PREFIX + partitionKey).trim(), fieldKeys);
        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public String hget(String k, String f) throws RedisException {
        if (k == null || k.isEmpty() || f == null || f.isEmpty())
            return null;
        try {
            return command.hget((KEY_PREFIX + k).trim(), f);

        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public List<String> hmget(String k, String... fields) throws RedisException {
        if (k == null || k.isEmpty())
            return null;
        try {
            return command.hmget((KEY_PREFIX + k).trim(), fields);

        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public Long hincrBy(String k, String field, long value) throws RedisException {
        if (k == null || k.isEmpty() || null == field || field.isEmpty())
            return null;
        try {
            return command.hincrBy((KEY_PREFIX + k).trim(), field, value);
        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }

    @Override
    public Long sadd(String k, String... members) throws RedisException {
        if (k == null || k.isEmpty() || members.length <= 0)
            return null;
        try {

            return command.sadd((KEY_PREFIX + k).trim(), members);

        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }

    @Override
    public Long sreplace(String k, String... members) throws RedisException {
        if (k == null || k.isEmpty() || members.length <= 0)
            return null;
        try {
            command.del((KEY_PREFIX + k).trim());
            return command.sadd((KEY_PREFIX + k).trim(), members);

        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }

    @Override
    public Boolean sismember(String k, String member) throws RedisException {
        if (k == null || k.isEmpty() || null == member)
            return null;
        try {
            return command.sismember((KEY_PREFIX + k).trim(), member);

        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public String srandmember(String k) throws RedisException {
        if (k == null || k.isEmpty())
            return null;
        try {
            return command.srandmember((KEY_PREFIX + k).trim());

        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public String spop(String k) throws RedisException {
        if (k == null || k.isEmpty())
            return null;
        try {
            return command.spop((KEY_PREFIX + k).trim());

        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public Long scard(String k) throws RedisException {
        if (k == null || k.isEmpty())
            return null;
        try {
            return command.scard((KEY_PREFIX + k).trim());

        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public Set<String> smembers(String k) throws RedisException {
        if (k == null || k.isEmpty())
            return null;
        try {
            return command.smembers((KEY_PREFIX + k).trim());

        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public Long srem(String k, String... members) throws RedisException {
        if (k == null || k.isEmpty()) {
            return null;
        }
        try {
            return command.srem((KEY_PREFIX + k).trim(), members);
        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.getInstance("4005", "RedisException occurred while " +
                    "removing the members from set."), e);
        }
    }

    @Override
    public Boolean exists(String k) throws RedisException {
        try {
            Boolean doesKeyExists = command.exists((KEY_PREFIX + k).trim());
            if (null == doesKeyExists) {
                log.error("null is not expected for exists command for key {}", KEY_PREFIX + k);
                return false;
            }
            return doesKeyExists;
        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public Long del(String k) throws RedisException {
        if (k == null || k.isEmpty())
            return 0L;
        try {
            return command.del((KEY_PREFIX + k).trim());
        } catch (Exception e) {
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
            return command.del(prefixedKeys);
        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }

    @Override
    public void stop() {

        command.unsubscribe();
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
            return command.expire((KEY_PREFIX + k).trim(), seconds);
        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }

    @Override
    public Long expireAt(String k, Long unixTime) throws RedisException {
        if (k == null || k.isEmpty() || unixTime <= 0L)
            return 0L;
        try {
            return command.expireAt((KEY_PREFIX + k).trim(), unixTime);
        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }

    @Override
    public Long rpush(String k, String... strings) {
        if (k == null || k.isEmpty() || strings.length <= 0)
            return null;
        try {
            return command.rpush((KEY_PREFIX + k).trim(), strings);

        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }

    @Override
    public Long lpush(String k, String... strings) {
        if (k == null || k.isEmpty() || strings.length <= 0)
            return null;
        try {
            return command.lpush((KEY_PREFIX + k).trim(), strings);

        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }


    @Override
    public String lpop(String k) {
        if (k == null || k.isEmpty())
            return null;
        try {
            return command.lpop((KEY_PREFIX + k).trim());

        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public List<String> lrange(String k, long start, long end) {
        if (k == null || k.isEmpty())
            return null;
        try {
            return command.lrange((KEY_PREFIX + k).trim(), start, end);

        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public Long lrem(String k, long count, String value) {
        if (k == null || k.isEmpty())
            return null;
        try {
            return command.lrem((KEY_PREFIX + k).trim(), count, value);

        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public Long llen(String k) throws RedisException {
        if (k == null || k.isEmpty())
            return null;
        try {
            return command.llen((KEY_PREFIX + k).trim());

        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public Long zadd(String k, Map<String, Double> scoreMembers) throws RedisException {
        if (k == null || k.isEmpty() || scoreMembers.size() <= 0)
            return null;
        try {
            return command.zadd((KEY_PREFIX + k).trim(), scoreMembers);

        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }

    @Override
    public Set<String> zrange(String k, long start, long end) throws RedisException {
        if (k == null || k.isEmpty())
            return null;
        try {
            return command.zrange((KEY_PREFIX + k).trim(), start, end);

        } catch (Exception e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }
}
