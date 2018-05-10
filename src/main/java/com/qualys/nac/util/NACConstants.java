package com.qualys.nac.util;

public class NACConstants {

    //Logging Constants
    public static final String CUSTOMER_UUID = "customerUUId";
    public static final String LE_ID = "leId";

    //Kafka configuration constants
    public static String NUM_OF_RETRIES = "num.of.tries";

    //Kafka Topics
    public static String NAC_ASSET_DISCOVERY_TOPIC_NAME = "nac-asset-discovery-topic-producer";
    public static String NAC_PASSIVE_SCANNER_TOPIC_NAME = "nac-passive-scanner-topic-producer";
    public static String NAC_PASSIVE_SCANNER_TRAFFIC_TOPIC_NAME = "nac-passive-scanner-traffic-topic-producer";
    public static String NAC_TRAFFIC_FLOW_TOPIC_NAME = "nac-traffic-flow-topic-producer";
    public static String NAC_TCP_TOPIC_NAME = "nac-tcp-topic-producer";
    public static String NAC_TLS_TOPIC_NAME = "nac-tls-topic-producer";
    public static String NAC_HTTPUSER_TOPIC_NAME = "nac-httpuser-topic-producer";
    public static String NAC_DHCP_TOPIC_NAME = "nac-dhcp-topic-producer";
    public static String NAC_ALL_TOPIC_NAME = "nac-all-topic-producer";
    public static String NAC_PS_HEALTH_TOPIC_NAME = "nac-passive-scanner-health-topic-producer";
    public static String NAC_PASSIVE_SCANNER_INIT_TOPIC_NAME = "nac-passive-scanner-init-topic-producer";

    // Redis KEY Seperator
    public static final String CACHE_KEY_SEPERATOR = ":";


}
