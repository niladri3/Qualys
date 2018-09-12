package com.qualys.nac.mgmt;

import java.util.Map;

public abstract class AbstractHealthChecker {

    public static final String STATUS = "status";
    public static final String UP_COUNT = "up-count";
    public static final String DOWN_COUNT = "down-count";
    public static final String REDIS_HEALTH_CHECK = "HealthCheck-";

    protected abstract boolean doHealthCheck(Map<String, Object> healthMap) throws Exception;
}
