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
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

@Slf4j
public abstract class MonitoringConfiguration {

    @Value("${spring.application.name}")
    private String applicationName;

    @Value("${graphite.reporting-delay}")
    private long reporting_delay;

    @Value("${graphite.host:na}")
    private String graphiteHost;

    @Value("${graphite.port:0}")
    private int graphitePort;

    @Value("${graphite.prefix:na}")
    private String prefix;

    @Value("${replica.slot}")
    private String replicaSlot;

    @Value("${graphite.enabled:true}")
    private Boolean enabled;

    @SuppressWarnings("SpringJavaAutowiringInspection")
    @Autowired
    private MetricRegistry registry;

    @Autowired
    private HealthCheckRegistry healthChecks;

    @Bean
    public GraphiteReporter graphiteReporter() {
        if(!replicaSlot.isEmpty()) {
            prefix = prefix + ".replica-" + replicaSlot;
        }
        log.info("Creating Graphite Reporter with prefix {}", prefix);
        if (!"na".equals(graphiteHost) && null != enabled && enabled) {
            Graphite graphite = new Graphite(graphiteHost, graphitePort);
            GraphiteReporter reporter = GraphiteReporter.forRegistry(registry).prefixedWith(prefix).build(graphite);
            if (graphiteHost != null && !graphiteHost.trim().equals("")) {
                reporter.start(reporting_delay, TimeUnit.MILLISECONDS);

            }
            return reporter;
        }
        return null;
    }

    /*
     * Method, if called, creates all the metrics with reflections,
     * by using the metric or field names
     */
    protected void initialize(Field[] fields) {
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
        registerJVMMetrics();
        healthChecks.register("DEAD_LOCK_DETECTOR", new ThreadDeadlockHealthCheck());
    }

    private void registerJVMMetrics() {
        registerAllMetricSet("jvm.memory", new MemoryUsageGaugeSet());
        registerAllMetricSet("jvm.gc", new GarbageCollectorMetricSet());
        registerAllMetricSet("jvm.threads", new ThreadStatesGaugeSet());
        registerMetric("file-descriptors", new FileDescriptorRatioGauge());
        registerMetric("os", new OperatingSystemGaugeSet());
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
}