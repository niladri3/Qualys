package com.qualys.nac.service;

import com.qualys.common.logging.service.Logger;
import com.qualys.common.logging.service.LoggingService;
import com.qualys.platform.client.commands.Command;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.search.MeterNotFoundException;
import io.micrometer.core.instrument.search.Search;
import io.prometheus.client.Counter;
import io.prometheus.client.Summary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;

@Service
@EnableScheduling
@ConditionalOnBean(value = Command.class)
public class PrometheusMetricsCollectorService {

    @Autowired
    private LoggingService loggingService;

    private Logger logger;

    @Autowired(required = false)
    private Command command;

    private MeterRegistry meterRegistry;

    public PrometheusMetricsCollectorService(MeterRegistry meterRegistry) {
        this.meterRegistry = meterRegistry;
    }

    @PostConstruct
    public void init() {

        logger = loggingService.getLogger(this.getClass());
    }

    @Scheduled(initialDelayString = "${scheduler.prometheusMetricObserver.initialDelay:60000}",
            fixedRateString = "${scheduler.prometheusMetricObserver.fixedDelay:60000}")
    protected void reportMetrics() {

        command.getMetrics().forEach((k, v) -> {
            try {
                Search search = meterRegistry.find((String) k);
                if (null != search && (null != search.counter() || null != search.gauge())) {
                    meterRegistry.remove(search.meter());
                }
            } catch (MeterNotFoundException m) {

            }

            if (v instanceof Counter) {
                Counter counter = (Counter) v;
                meterRegistry.counter((String) k).increment((long) counter.get());
            }
            if (v instanceof Summary) {
                Summary summary = (Summary) v;
				meterRegistry.gauge((String) k+"_90th", summary.get().quantiles.get(0.90));
				meterRegistry.gauge((String) k+"_95th", summary.get().quantiles.get(0.95));
            }
        });
    }
}


