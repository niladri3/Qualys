package com.qualys.nac.config;

import com.qualys.common.logging.service.Logger;
import com.qualys.common.logging.service.LoggingService;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.retry.RetryPolicy;
import org.springframework.retry.backoff.BackOffPolicy;
import org.springframework.retry.backoff.ExponentialBackOffPolicy;
import org.springframework.retry.policy.ExceptionClassifierRetryPolicy;
import org.springframework.retry.policy.SimpleRetryPolicy;
import org.springframework.retry.support.RetryTemplate;

import java.util.HashMap;
import java.util.Map;

/**
 * @author prokade
 */
@Configuration
public class CephRetryConfiguration {
    private Logger logger;

    @Value("${ceph.retry.noOfRetries:5}")
    private int noOfRetries;

    @Value("${ceph.retry.backoffIntervalMultiplier:2}")
    private int backoffIntervalMultiplier;

    @Value("${ceph.retry.backoffInitialInterval:1000}")
    private long backoffInitialInterval;

    @Value("${ceph.retry.backoffMaxInterval:10000}")
    private long backoffMaxInterval;

    @Getter
    private RetryTemplate retryTemplate;

    @Autowired
    private LoggingService loggingService;

    @Bean
    @Qualifier("cephRetryTemplate")
    public RetryTemplate retryCephTemplate() {
        RetryTemplate template = new RetryTemplate();
        //Set retry policy
        RetryPolicy retryPolicy = getRetryPolicy();
        template.setRetryPolicy(retryPolicy);

        BackOffPolicy backOffPolicy = getBackOffPolicy();
        template.setBackOffPolicy(backOffPolicy);
        this.retryTemplate = template;
        return template;
    }

    private RetryPolicy getRetryPolicy() {
        //Create a simple retry policy.
        Map<Class<? extends Throwable>, RetryPolicy> policyMap = new HashMap<>();
        SimpleRetryPolicy simpleRetryPolicy = new SimpleRetryPolicy();
        simpleRetryPolicy.setMaxAttempts(noOfRetries);
        policyMap.put(RuntimeException.class, simpleRetryPolicy);


        ExceptionClassifierRetryPolicy exceptionClassifierRetryPolicy = new ExceptionClassifierRetryPolicy();
        exceptionClassifierRetryPolicy.setPolicyMap(policyMap);
        return exceptionClassifierRetryPolicy;
    }

    private BackOffPolicy getBackOffPolicy() {
        ExponentialBackOffPolicy exponentialBackOffPolicy = new ExponentialBackOffPolicy();
        exponentialBackOffPolicy.setMultiplier(backoffIntervalMultiplier);
        exponentialBackOffPolicy.setMaxInterval(backoffMaxInterval);
        exponentialBackOffPolicy.setInitialInterval(backoffInitialInterval);
        return exponentialBackOffPolicy;
    }
}
