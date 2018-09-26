package com.qualys.nac.config;

import com.codahale.metrics.*;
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
import org.springframework.util.StringUtils;

import javax.annotation.PostConstruct;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Field;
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
        reporter.start(reporting_delay, TimeUnit.MILLISECONDS);
        //log.info("Started Metrics for registry - " + Arrays.toString(registry.getNames().toArray()) + " for applicationName - " + applicationName);
        return reporter;
    }

    /*
    * Method, if called, creates all the metrics with reflections,
    * by using the metric or field names
    */
    public void initialize(Field[] fields) {
        boolean isAccessible;
        for (Field field : fields) {
            try {
                // check first if the field is a metric,
                // if yes, check if field has @MetricName annotation
                // if yes, create metric by that name,
                // else use the field name as metric name
                if (field.getType() == Meter.class) {
                    isAccessible = field.isAccessible();
                    field.set(this, this.registry.meter(this.getMetricName(field)));
                    field.setAccessible(isAccessible);
                } else if (field.getType() == Timer.class) {
                    isAccessible = field.isAccessible();
                    field.set(this, this.registry.timer(this.getMetricName(field)));
                    field.setAccessible(isAccessible);
                }
            } catch (IllegalAccessException e) {
                log.error("Error while initializing the metrics through reflections", e);
            }
        }
    }

    private String getMetricName(Field field) {
        return field.isAnnotationPresent(MetricName.class) ?
                (!StringUtils.isEmpty(field.getAnnotation(MetricName.class).value()) ?
                        field.getAnnotation(MetricName.class).value() : field.getName()) :
                field.getName();
    }

    /*
    * Annotation class to give metric name,
    * the metric with value of this annotation would be created dynamically
    */
    @Target({ElementType.FIELD})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface MetricName {
        String value() default "";
    }

    @PostConstruct
    public void registerMetrics() {
        MetricSet standardMetrics = () -> {
            Map<String, Metric> metrics = new HashMap<>();
            metrics.put("GC", new GarbageCollectorMetricSet());
            metrics.put("MEMORY_USAGE", new MemoryUsageGaugeSet());
            metrics.put("OS", new OperatingSystemGaugeSet());
            metrics.put("THREAD_STATE", new ThreadStatesGaugeSet());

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