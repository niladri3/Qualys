package com.qualys.nac.config;

import com.codahale.metrics.Metric;
import com.codahale.metrics.MetricRegistry;
import com.codahale.metrics.MetricSet;
import com.codahale.metrics.Timer;
import com.codahale.metrics.graphite.Graphite;
import com.codahale.metrics.graphite.GraphiteReporter;
import com.codahale.metrics.health.HealthCheckRegistry;
import com.codahale.metrics.health.jvm.ThreadDeadlockHealthCheck;
import com.codahale.metrics.jvm.FileDescriptorRatioGauge;
import com.codahale.metrics.jvm.GarbageCollectorMetricSet;
import com.codahale.metrics.jvm.MemoryUsageGaugeSet;
import com.codahale.metrics.jvm.ThreadStatesGaugeSet;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;

import javax.annotation.PostConstruct;
import java.net.InetSocketAddress;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

@Slf4j
public abstract class MonitoringConfiguration {

    @Value("${spring.application.name}")
    private String applicationName;

    @Value("${graphite.reporting-delay}")
    private long reporting_delay;

    @Value("${graphite.host}")
    private String graphiteHost;

    @Value("${graphite.port}")
    private int graphitePort;

    @SuppressWarnings("SpringJavaAutowiringInspection")
    @Autowired
    private MetricRegistry registry;

    @Autowired
    private HealthCheckRegistry healthChecks;

    private String TIMER_METRIC = "-Time";
    private String METER_METRIC = "-Meter";
    private String COUNTER_METRIC = "-Counter";
    private String EXCEPTION_METRIC = "-Exception";

    @Bean(destroyMethod = "stop")
    public GraphiteReporter graphiteReporter() {
        //FIXME - Remove the tcp based sender and use the udp based sender
        final Graphite graphite = new Graphite(new InetSocketAddress(graphiteHost, graphitePort));
        // final GraphiteSender graphite = new GraphiteUDP(new InetSocketAddress(graphiteHost, graphitePort));
        final GraphiteReporter reporter = GraphiteReporter.forRegistry(registry).prefixedWith(applicationName).build(graphite);
        reporter.start(reporting_delay, TimeUnit.SECONDS);
        //log.info("Started Metrics for registry - " + Arrays.toString(registry.getNames().toArray()) + " for applicationName - " + applicationName);
        return reporter;
    }

    @PostConstruct
    public void registerMetrics() {
        MetricSet standardMetrics = () -> {
            Map<String, Metric> metrics = new HashMap<>();
            metrics.put("GC", new GarbageCollectorMetricSet());
            metrics.put("MEMORY_USAGE", new MemoryUsageGaugeSet());
            metrics.put("OS", new OperatingSystemGaugeSet());
            //FIXME - A metric named THREAD_STATE.timed_waiting.count already exists
            //metrics.put("THREAD_STATE", new ThreadStatesGaugeSet());

            return metrics;
        };
        registry.registerAll(standardMetrics);

        registerJVMMetrics();

        healthChecks.register("DEAD_LOCK_DETECTOR", new ThreadDeadlockHealthCheck());
        registerCustomMetrics();
    }

    public void registerJVMMetrics() {
        registerAllMetricSet("jvm.memory", new MemoryUsageGaugeSet());
        registerAllMetricSet("jvm.gc", new GarbageCollectorMetricSet());
        registerAllMetricSet("jvm.threads", new ThreadStatesGaugeSet());
        registerMetric("file-descriptors", new FileDescriptorRatioGauge());
    }

    private void registerAllMetricSet(String metricPrefix, MetricSet metrics) {
        for (Map.Entry<String, Metric> entry : metrics.getMetrics().entrySet()) {
            if (entry.getValue() instanceof MetricSet) {
                registerAllMetricSet(MetricRegistry.name(metricPrefix, entry.getKey()), (MetricSet) entry.getValue());
            } else {
                Set<String> registeredMetrics = registry.getNames();
                try {
                    if (!registeredMetrics.contains(entry.getKey()))
                        registry.register(MetricRegistry.name(metricPrefix, entry.getKey()), entry.getValue());
                } catch (IllegalArgumentException e) {
                    log.warn("Exception while registering metric : [{}]", entry.getKey(), e);
                }
            }
        }
    }

    private void registerMetric(String metricPrefix, Metric metrics) {
        Set<String> registeredMetrics = registry.getNames();
        try {
            if (!registeredMetrics.contains(metrics.toString()))
                registry.register(metricPrefix, metrics);
        } catch (IllegalArgumentException e) {
            log.warn("Exception while registering metric : [{}]", metrics, e);
        }
    }

    protected abstract void registerCustomMetrics();

    public void registerTimer(GraphiteMetric graphiteMetric) {
        registry.timer(MetricRegistry.name(graphiteMetric.getClassName(), graphiteMetric.getName(), TIMER_METRIC));
    }

    public void registerMeter(GraphiteMetric graphiteMetric) {
        registry.meter(MetricRegistry.name(graphiteMetric.getClassName(), graphiteMetric.getName(), METER_METRIC));
    }

    public void registerCounter(GraphiteMetric graphiteMetric) {
        registry.counter(MetricRegistry.name(graphiteMetric.getClassName(), graphiteMetric.getName(), COUNTER_METRIC));
    }

    public void registerExceptionMeter(GraphiteMetric graphiteMetric) {
        registry.meter(MetricRegistry.name(graphiteMetric.getClassName(), graphiteMetric.getName(), EXCEPTION_METRIC));
    }

    public Timer.Context startTimer(GraphiteMetric graphiteMetric) {
        return registry.getTimers().get(MetricRegistry.name(graphiteMetric.getClassName(), graphiteMetric.getName(), TIMER_METRIC)).time();
    }

    public void markMeter(GraphiteMetric graphiteMetric) {
        registry.getMeters().get(MetricRegistry.name(graphiteMetric.getClassName(), graphiteMetric.getName(), METER_METRIC)).mark();
    }

    public void markMeter(GraphiteMetric graphiteMetric, long count) {
        registry.getMeters().get(MetricRegistry.name(graphiteMetric.getClassName(), graphiteMetric.getName(), METER_METRIC)).mark(count);
    }

    public void markExceptionMeter(GraphiteMetric graphiteMetric) {
        registry.getMeters().get(MetricRegistry.name(graphiteMetric.getClassName(), graphiteMetric.getName(), EXCEPTION_METRIC)).mark();
    }

    public void markExceptionMeter(GraphiteMetric graphiteMetric, long count) {
        registry.getMeters().get(MetricRegistry.name(graphiteMetric.getClassName(), graphiteMetric.getName(), EXCEPTION_METRIC)).mark(count);
    }

    public void incrementCounter(GraphiteMetric graphiteMetric) {
        registry.getCounters().get(MetricRegistry.name(graphiteMetric.getClassName(), graphiteMetric.getName(), COUNTER_METRIC)).inc();
    }

    public void incrementCounter(GraphiteMetric graphiteMetric, long count) {
        registry.getCounters().get(MetricRegistry.name(graphiteMetric.getClassName(), graphiteMetric.getName(), COUNTER_METRIC)).inc(count);
    }
}