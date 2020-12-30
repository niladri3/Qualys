package com.qualys.nac.service;

import com.qualys.libraries.dynomite.metrics.prometheus.GenericMetrics;
import com.qualys.libraries.dynomite.metrics.prometheus.PrometheusMetricObserver;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.Iterator;

@Service
@EnableScheduling
public class PrometheusMetricsCollectorService {

    @Autowired
    private MeterRegistry meterRegistry;

    private PrometheusMetricObserver prometheusMetricObserver = new PrometheusMetricObserver("");

    @Scheduled(initialDelayString = "${scheduler.prometheusMetricObserver.initialDelay}",
            fixedRateString = "${scheduler.prometheusMetricObserver.fixedDelay}")
    protected void reportMetrics() {
        Iterator<GenericMetrics> metrics = (Iterator<GenericMetrics>) prometheusMetricObserver.getMetrics();
        while (metrics.hasNext()) {
            GenericMetrics map = metrics.next();
            meterRegistry.counter(map.getPrefix());
            System.out.println(map.getPrefix() + ":" + map.getValue());
        }
    }

}
