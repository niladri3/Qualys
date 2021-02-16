package com.qualys.nac.config;

public class MonitoringConstants {
    public static final String NAME_SEPARATOR = "_";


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

    //Ceph Read/Write failure metrics
    public static final String CEPH_PREFIX = "ceph";
    public static final String CEPH_WRITE_FAILURES = CEPH_PREFIX + NAME_SEPARATOR + "WRITE_FAILURES";
    public static final String CEPH_READ_FAILURES = CEPH_PREFIX + NAME_SEPARATOR + "READ_FAILURES";
}
