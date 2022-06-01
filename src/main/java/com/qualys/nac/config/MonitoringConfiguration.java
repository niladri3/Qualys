package com.qualys.nac.config;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.StringUtils;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Field;

@Slf4j
public abstract class MonitoringConfiguration {

    @Value("${spring.application.name}")
    private String applicationName;

    @Autowired
    private MeterRegistry registry;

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
                // if yes, create metric by that domainName,
                // else use the field domainName as metric domainName
                if (field.getType() == Counter.class) {
                    isAccessible = field.isAccessible();
                    field.set(this, this.registry.counter(this.getMetricName(field)));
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
        return applicationName + MonitoringConstants.NAME_SEPARATOR + (field.isAnnotationPresent(MetricName.class) ?
                (!StringUtils.isEmpty(field.getAnnotation(MetricName.class).value()) ?
                        field.getAnnotation(MetricName.class).value() : field.getName()) :
                field.getName());
    }

    /*
     * Annotation class to give metric domainName,
     * the metric with value of this annotation would be created dynamically
     */
    @Target({ElementType.FIELD})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface MetricName {
        String value() default "";
    }
}