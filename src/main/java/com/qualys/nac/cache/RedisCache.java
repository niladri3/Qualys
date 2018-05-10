package com.qualys.nac.cache;

import com.netflix.dyno.connectionpool.exception.DynoException;
import com.netflix.dyno.jedis.DynoJedisClient;
import com.qualys.common.code.RedisErrorCode;
import com.qualys.common.exception.RedisException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.SerializationUtils;

import java.util.List;
import java.util.Map;

@Slf4j
public class RedisCache implements Cache<Object, Object> {

    private static DynoJedisClient client = null;
    private static String KEY_PREFIX;

    public RedisCache(String cachePrefix, DynoJedisClient dynoJedisClient) throws RedisException {
        client = dynoJedisClient;
        KEY_PREFIX = cachePrefix;
    }

    @Override
    public Object get(Object k) throws RedisException {
        try {
            if (k == null)
                return null;

            Long t1 = System.currentTimeMillis();
            byte[] o = client.get((KEY_PREFIX + k).trim().getBytes());

            if(log.isDebugEnabled())
                log.debug("Redis get time ==> " + (System.currentTimeMillis() - t1));

            if (o == null)
                return null;

            t1 = System.currentTimeMillis();
            Object value = SerializationUtils.deserialize(o);

            if(log.isDebugEnabled())
                log.debug("Time to deserialize data after Redis ==> " + (System.currentTimeMillis() - t1));

            return value;
        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public String get(String k) throws RedisException {
        try {
            if (k == null || k.isEmpty())
                return null;

            return client.get((KEY_PREFIX + k));

        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public String set(String k, String v) throws RedisException {
        try {
            if (k == null || v == null || k.isEmpty())
                return null;

            return client.set((KEY_PREFIX + k).trim(), v);

        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }

    @Override
    public Boolean set(Object k, Object v) throws RedisException {
        try {
            if (k == null || v == null)
                return false;

            Long t1 = System.currentTimeMillis();
            byte[] b = SerializationUtils.serialize(v);
            Long t2 = System.currentTimeMillis();

            if(log.isDebugEnabled())
                log.debug("Time to Serialize==> " + (t2 - t1));

            client.set((KEY_PREFIX + k).trim().getBytes(), b);

            if(log.isDebugEnabled())
                log.debug("Redis write time ==> " + (System.currentTimeMillis() - t2));

            return true;
        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }

    @Override
    public String setex(String k, String v, int seconds) throws RedisException {
        try {
            if (k == null || v == null)
                return null;

            return client.setex((KEY_PREFIX + k).trim(), seconds, v);
        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }

    @Override
    public Boolean setex(Object k, Object v, int seconds) throws RedisException {
        try {
            if (k == null || v == null)
                return false;

            Long t1 = System.currentTimeMillis();
            byte[] b = SerializationUtils.serialize(v);
            Long t2 = System.currentTimeMillis();

            if(log.isDebugEnabled())
                log.debug("Time to Serialize==> " + (t2 - t1));

            client.setex((KEY_PREFIX + k).trim().getBytes(), seconds, b);

            if(log.isDebugEnabled())
                log.debug("Redis write time==> " + (System.currentTimeMillis() - t2));

            return true;
        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }

    @Override
    public String hmset(String k, Map<String, String> v) throws RedisException {
        try {
            if (k == null || v == null || k.isEmpty())
                return null;

            return client.hmset((KEY_PREFIX + k).trim(), v);

        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_WRITE_EXCEPTION, e);
        }
    }

    @Override
    public Map<String, String> hgetall(String k) throws RedisException {
        try {
            if (k == null || k.isEmpty())
                return null;

            return client.hgetAll((KEY_PREFIX + k).trim());

        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public String hget(String k, String f) throws RedisException {
        try {
            if (k == null || k.isEmpty() || f == null || f.isEmpty())
                return null;

            return client.hget((KEY_PREFIX + k).trim(), f);

        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public List<String> hmget(String k, String ... fields) throws RedisException {
        try {
            if (k == null || k.isEmpty())
                return null;

            return client.hmget((KEY_PREFIX + k).trim(), fields);

        } catch (IllegalArgumentException | IllegalStateException | DynoException e) {
            throw new RedisException(RedisErrorCode.REDIS_READ_EXCEPTION, e);
        }
    }

    @Override
    public Boolean exists(Object k) throws RedisException {
        return client.exists((KEY_PREFIX + k).trim());
    }

    @Override
    public void delete(Object k) throws RedisException {
        if (k == null)
            return;

        Long t = System.currentTimeMillis();
        client.del((KEY_PREFIX + k).trim());

        if(log.isDebugEnabled())
            log.debug("Redis del time ==> " + (System.currentTimeMillis() - t));
    }

    @Override
    public void stop() {
        client.stopClient();
    }

    @Override
    public String getKeyPrefix() {
        return KEY_PREFIX;
    }
}
