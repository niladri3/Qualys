package com.qualys.nac.service;

import com.qualys.common.logging.service.Logger;
import com.qualys.common.logging.service.LoggingService;
import com.qualys.libraries.mom.QkafkaClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

@Service
public class NACKafkaService {

    @Autowired
    LoggingService loggingService;

    private Logger logger;

    @Value("${spring.cloud.consul.host}")
    private String consulHost;

    @Value("${spring.cloud.consul.port}")
    private String consulPort;

    @Value("${spring.cloud.consul.config.prefix}")
    private String consulPrefix;

    @Value("${kafkaClientFileName}")
    private String kafkaClientFileName;

    @PostConstruct
    private void init() {
        logger = loggingService.getLogger(this.getClass());
    }

    /**
     * Load Kafka Module
     */
    public void load() {
        logger.debug("Loading Kafka Module");
        logger.debug("consulHost System Property value is -- " + consulHost);
        logger.debug("consulPort System Property value is -- " + consulPort);

        String consulBaseUrl = "http://" + consulHost + ":" + consulPort;

        logger.debug("consulBaseURL System Property value is -- " + consulBaseUrl);
        logger.debug("consulPrefix System Property value is -- " + consulPrefix);
        if(StringUtils.isEmpty(kafkaClientFileName))
            kafkaClientFileName = "kafka-client.yml";
        logger.debug("Kafka Client File Name System Property value is -- " + kafkaClientFileName);

        QkafkaClient.loadConfiguration(consulBaseUrl, consulPrefix, kafkaClientFileName);
        logger.debug("Loaded Kafka Module");
    }

    @PreDestroy
    private void close() {
        logger.debug("Shutting Kafka Module");
        QkafkaClient.shutdown();
        logger.debug("Shut Kafka Module");
    }
}
