/*package com.qualys.nac.mgmt;

import com.ecwid.consul.v1.ConsulClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HealthConfigurations {

    @Value("${spring.application.name}")
    public String applicationName;

    @Autowired
    ConsulClient consulClient;

    @Bean
    @ConditionalOnMissingBean
    public ConsulHealthChecker consulHealthIndicator() {
        return new ConsulHealthChecker(consulClient, applicationName);
    }
}*/
