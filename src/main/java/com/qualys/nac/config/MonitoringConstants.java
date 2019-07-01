package com.qualys.nac.config;

public class MonitoringConstants {
    public static final String NAME_SEPARATOR = ".";

    /**
     * The default metric prefix , besides the application level prefix.
     */
    public static final String METRIC_PREFIX = "";

    //JVM Metrics
    //-------------------------------------------------------------------------------
    public static final String JVM_PREFIX = "jvm";
    public static final String JVM_MEMORY = METRIC_PREFIX + JVM_PREFIX + NAME_SEPARATOR + "memory";
    public static final String JVM_GC = METRIC_PREFIX + JVM_PREFIX + NAME_SEPARATOR + "gc";
    public static final String JVM_THREADS = METRIC_PREFIX + JVM_PREFIX + NAME_SEPARATOR + "threads";
    //-------------------------------------------------------------------------------

    //Application Metrics
    //-------------------------------------------------------------------------------
    public static final String APP_PREFIX = "app";
    public static final String APP_FILE_DESCRIPTORS = METRIC_PREFIX + APP_PREFIX + NAME_SEPARATOR + "file-descriptors";
    //-------------------------------------------------------------------------------

    //Exception Metrics
    //-------------------------------------------------------------------------------
    public static final String EXCEPTION_PREFIX = "exceptions";
    public static final String EXCEPTION_READ = METRIC_PREFIX + EXCEPTION_PREFIX + NAME_SEPARATOR + "read";
    public static final String EXCEPTION_WRITE = METRIC_PREFIX + EXCEPTION_PREFIX + NAME_SEPARATOR + "write";
    public static final String EXCEPTION_JOB = METRIC_PREFIX + EXCEPTION_PREFIX + NAME_SEPARATOR + "job";
    //-------------------------------------------------------------------------------

    //Connection Metrics
    //-------------------------------------------------------------------------------
    public static final String CONNECTION_PREFIX = "connection";
    public static final String CONNECTION_TIMEOUT = METRIC_PREFIX + CONNECTION_PREFIX + NAME_SEPARATOR + "timeout";
    //-------------------------------------------------------------------------------

    //Batch Metrics
    //-------------------------------------------------------------------------------
    public static final String BATCH_PREFIX = "batch";
    public static final String BATCH_READ = METRIC_PREFIX + BATCH_PREFIX + NAME_SEPARATOR + "read";
    public static final String BATCH_WRITE = METRIC_PREFIX + BATCH_PREFIX + NAME_SEPARATOR + "write";
    //-------------------------------------------------------------------------------

    //Job Metrics
    //-------------------------------------------------------------------------------
    public static final String JOB_PREFIX = "jobs";
    public static final String JOB_TIMER = METRIC_PREFIX + JOB_PREFIX + NAME_SEPARATOR + "timer";
    public static final String JOB_COUNT = METRIC_PREFIX + JOB_PREFIX + NAME_SEPARATOR + "count";
    //-------------------------------------------------------------------------------

    // Cassandra
    public static final String CASSANDRA_PREFIX = "cassandra";
    public static final String CASSANDRA_UPDATES = CASSANDRA_PREFIX + MonitoringConstants.NAME_SEPARATOR + "updates" +
            MonitoringConstants.NAME_SEPARATOR;
    public static final String CASSANDRA_READS = CASSANDRA_PREFIX + MonitoringConstants.NAME_SEPARATOR + "reads" +
            MonitoringConstants.NAME_SEPARATOR;
    public static final String CASSANDRA_READ_FAILURES = CASSANDRA_PREFIX + MonitoringConstants.NAME_SEPARATOR +
            "READ_FAILURES" + MonitoringConstants.NAME_SEPARATOR;
    public static final String CASSANDRA_WRITE_FAILURES = CASSANDRA_PREFIX + MonitoringConstants.NAME_SEPARATOR +
            "WRITE_FAILURES" + MonitoringConstants.NAME_SEPARATOR;
    //-------------------------------------------------------------------------------

    // Kafka Metrics
    public static final String KAFKA_PREFIX = "kafka";
    public static final String KAFKA_WRITE_DROPS_PREFIX = KAFKA_PREFIX + MonitoringConstants.NAME_SEPARATOR + "WRITE_DROPS"
            + MonitoringConstants.NAME_SEPARATOR;
    //-------------------------------------------------------------------------------

    // Redis
    public static final String REDIS_PREFIX = "redis";
    public static final String REDIS_WRITE_FAILURES = REDIS_PREFIX + MonitoringConstants.NAME_SEPARATOR +
            "WRITE_FAILURES";
    public static final String REDIS_READ_FAILURES = REDIS_PREFIX + MonitoringConstants.NAME_SEPARATOR +
            "READ_FAILURES";

    // Oracle DB
    public static final String ORACLE_DB_PREFIX = "oracle_db";
    public static final String ORACLE_DB_UPDATES = ORACLE_DB_PREFIX + MonitoringConstants.NAME_SEPARATOR + "updates" +
            MonitoringConstants.NAME_SEPARATOR;
    public static final String ORACLE_DB_READS = ORACLE_DB_PREFIX + MonitoringConstants.NAME_SEPARATOR + "reads" +
            MonitoringConstants.NAME_SEPARATOR;
    public static final String ORACLE_DB_READ_FAILURES = ORACLE_DB_PREFIX + MonitoringConstants.NAME_SEPARATOR +
            "READ_FAILURES" + MonitoringConstants.NAME_SEPARATOR;
    public static final String ORACLE_DB_WRITE_FAILURES = ORACLE_DB_PREFIX + MonitoringConstants.NAME_SEPARATOR +
            "WRITE_FAILURES" + MonitoringConstants.NAME_SEPARATOR;
    //-------------------------------------------------------------------------------
}
