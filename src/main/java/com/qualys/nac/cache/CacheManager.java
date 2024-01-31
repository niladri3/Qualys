package com.qualys.nac.cache;

import com.orbitz.consul.Consul;
import com.orbitz.consul.KeyValueClient;
import com.qualys.common.code.RedisErrorCode;
import com.qualys.common.exception.RedisException;
import com.qualys.common.logging.service.Logger;
import com.qualys.common.logging.service.LoggingService;
import com.qualys.nac.model.purge.AssetDeletePayload;
import com.qualys.platform.client.commands.Command;
import com.qualys.platform.client.core.RedisClient;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

@Component
@Slf4j
public class CacheManager {

    @Autowired
    private LoggingService loggingService;
    private Logger logger;

    private static final String GLOBAL_PREFIX = "NAC-";

    private static RedisClient client = null;
    private String consulHost;

    private String consulPort;

    private String consulPrefix;

    private String configFileName;

    private Command command;


    @Value("${cache.cluster.username}")
    private String username;

    @Value("${cache.cluster.password}")
    private String password;

    // For future use
    @Value("${trustStoreLocation}")
    private String trustStoreLocation;

    @Value("${trustStorePassword}")
    private String trustStorePassword;


    @PostConstruct
    public void init() throws RedisException {
        logger = loggingService.getLogger(CacheManager.class);
        String consulHost = System.getProperty("spring.cloud.consul.host");
        logger.info("consulHost System Property value is -- " + consulHost);
        if (null != consulHost) {
            String consulPort = System.getProperty("spring.cloud.consul.port");
            if (consulPort == null)
                consulPort = "80";

            String consulBaseURL = "http://" + consulHost + ":" + consulPort;
            String consulPrefix = System.getProperty("spring.cloud.consul.config.prefix");
            logger.info("Setting the consulBaseURL for Cache -- " + consulBaseURL);
            logger.info("Setting the consulPrefix for Cache -- " + consulPrefix);

            String jedisClientFileName = System.getProperty("jedisClientFileName");

            if (StringUtils.isEmpty(jedisClientFileName))
                jedisClientFileName = "jedis-client.yml";

            logger.info("Setting the jedisClientFileName for Cache -- " + jedisClientFileName);
            if (isRedisConfigured(consulPrefix, consulBaseURL, jedisClientFileName)) {
                try {
                    client = new RedisClient(consulBaseURL, consulPrefix, jedisClientFileName)
                            .withTrustStorePassword(trustStorePassword);
                    command = client.subscribe(username, password);
                    logger.debug("Remote Redis cache is initialized successfully");
                } catch (Exception ex) {
                    throw new RedisException(RedisErrorCode.REDIS_CONFIGURATION_EXCEPTION, ex);
                }
            } else {
                logger.info("Redis may not require or not configured properly");
            }
        }


    }

    private boolean isRedisConfigured(String consulPrefix, String consulBaseURL, String configFileName) {
        Consul consul = Consul.builder().withUrl(consulBaseURL).build();
        KeyValueClient keyValueClient = consul.keyValueClient();
        String configKey = consulPrefix + "/" + configFileName;
        return keyValueClient.getValueAsString(configKey).isPresent();
    }

    public Cache getCache(CacheEnum cacheConstant, String prefix) {
        if (cacheConstant.getCache().equalsIgnoreCase(CacheEnum.REMOTE.getCache()) && null != command) {
            return new RedisCache(GLOBAL_PREFIX.concat(prefix == null ? "" : prefix), command);
        } else
            return null;
    }

    public static boolean isCacheEnabled() {
        return client != null;
    }

    @PreDestroy
    private void closeConnection() {
        command.unsubscribe();
    }
}
