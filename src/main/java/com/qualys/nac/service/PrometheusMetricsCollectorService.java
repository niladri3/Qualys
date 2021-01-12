package com.qualys.nac.service;

import com.qualys.libraries.dynomite.metrics.prometheus.GenericMetrics;
import com.qualys.libraries.dynomite.metrics.prometheus.PrometheusMetricObserver;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.search.MeterNotFoundException;
import io.micrometer.core.instrument.search.Search;
import io.prometheus.client.Counter;
import io.prometheus.client.Gauge;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.Iterator;

@Service
@EnableScheduling
public class PrometheusMetricsCollectorService {

    private MeterRegistry meterRegistry;

    public PrometheusMetricsCollectorService(MeterRegistry meterRegistry) {
        this.meterRegistry = meterRegistry;
    }

    private PrometheusMetricObserver prometheusMetricObserver = new PrometheusMetricObserver("");

    @Scheduled(initialDelayString = "${scheduler.prometheusMetricObserver.initialDelay}",
            fixedRateString = "${scheduler.prometheusMetricObserver.fixedDelay}")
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
        }
    }

}
