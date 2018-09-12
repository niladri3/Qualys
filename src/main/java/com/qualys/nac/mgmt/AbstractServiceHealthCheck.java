package com.qualys.nac.mgmt;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.qualys.common.exception.ServiceException;
import com.qualys.common.logging.service.Logger;
import com.qualys.common.logging.service.LoggingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.LinkedHashMap;
import java.util.Map;

@Component(value = "fim-api-service")
public abstract class AbstractServiceHealthCheck implements HealthIndicator {

    @Value("${spring.application.name}")
    private String applicationName;

    @Value("${spring.application.version}")
    private String applicationVersion;

    //Cassandra
    protected static final String REDIS = "redis";
    //ElasticSearch
    protected static final String ES = "elasticsearch";
    //Cassandra
    protected static final String CAS = "cassandra";
    //Consul
    private static final String CONSUL = "consul";

    private static final String STATUS = "status";

    @Autowired
    ConsulHealthChecker consulHealthIndicator;

    @Autowired
    private LoggingService loggingService;
    private Logger logger;
    private ObjectMapper objectMapper;

    @PostConstruct
    private void init() {
        logger = loggingService.getLogger(this.getClass());
        objectMapper = new ObjectMapper();
    }

    public Health health() {
        Health.Builder builder = new Health.Builder();
        builder.withDetail("name", applicationName);
        builder.withDetail("version", applicationVersion);

        boolean healthStatus = true;
        try {
            //Check Consul
            healthStatus = checkConsulHealth(builder, healthStatus);

            healthStatus = processHealth(builder, healthStatus);
        } catch (Exception e) {
            builder.down(e);
            healthStatus = false;
            logger.error(new ServiceException(HealthCheckErrorCode.HEALTH_CHECK_ERROR, e));
        }

        if(healthStatus) {
            logger.setContext(STATUS, HealthStatus.UP.getValue());
            logger.info("Health check completed successfully");
        } else {
            logger.setContext(STATUS, HealthStatus.DOWN.getValue());
            logger.info("Health check failed");
        }
        return builder.build();
    }

    abstract Boolean processHealth(Health.Builder builder, boolean healthStatus) throws Exception;

    private boolean checkConsulHealth(Health.Builder builder, boolean healthStatus) {
        Map<String, Object> healthMap = new LinkedHashMap<>();
        boolean status = consulHealthIndicator.doHealthCheck(healthMap);
        updateHealthInfo(builder, healthStatus, status, CONSUL, healthMap);
        return status;
    }

    void updateHealthInfo(Health.Builder builder, boolean healthStatus, boolean status, String name, Map<String, Object> healthMap) {
        if(healthStatus && status) {
            builder.up();
        } else {
            builder.down();
        }
        builder.withDetail(name, healthMap);
        try {
            logger.setContext(name, objectMapper.writeValueAsString(healthMap));
        } catch (Exception e) {
            logger.error(new ServiceException(HealthCheckErrorCode.HEALTH_JSON_ERROR, e));
        }
    }
}

