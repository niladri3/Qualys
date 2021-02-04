package com.qualys.nac.service;

import com.qualys.common.logging.service.Logger;
import com.qualys.common.logging.service.LoggingService;
import com.qualys.libraries.dynomite.metrics.prometheus.GenericMetrics;
import com.qualys.libraries.dynomite.metrics.prometheus.PrometheusMetricObserver;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.search.MeterNotFoundException;
import io.micrometer.core.instrument.search.Search;
import io.prometheus.client.Counter;
import io.prometheus.client.Gauge;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.Iterator;

@Service
@EnableScheduling
public class PrometheusMetricsCollectorService {

    @Autowired
    private LoggingService loggingService;
    private Logger logger;

    private MeterRegistry meterRegistry;

    public PrometheusMetricsCollectorService(MeterRegistry meterRegistry) {
        this.meterRegistry = meterRegistry;
    }

    private PrometheusMetricObserver prometheusMetricObserver = new PrometheusMetricObserver("");

    @PostConstruct
    public void init() {
        logger = loggingService.getLogger(this.getClass());
    }

    @Scheduled(initialDelayString = "${scheduler.prometheusMetricObserver.initialDelay:60000}",
            fixedRateString = "${scheduler.prometheusMetricObserver.fixedDelay:60000}")
    protected void reportMetrics() {

        Iterator<GenericMetrics> metrics = (Iterator<GenericMetrics>) prometheusMetricObserver.getMetrics();
        while (metrics.hasNext()) {
            GenericMetrics map = metrics.next();

            try {
                Search search = meterRegistry.find(map.getPrefix());
                if (null != search && (null != search.counter()) || null != search.gauge()) {
                    meterRegistry.remove(search.meter());
                }
            } catch (MeterNotFoundException m) {

            }

            if (map.getName() instanceof Gauge) {
                meterRegistry.gauge(map.getPrefix(), ((Long) map.getValue()).doubleValue());
            } else if (map.getName() instanceof Counter) {
                meterRegistry.counter(map.getPrefix()).increment((double) map.getValue());
            }
            logger.debug(map.getPrefix() + ":" + map.getValue());
        }
    }

}
