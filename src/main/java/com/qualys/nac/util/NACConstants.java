package com.qualys.nac.util;

import java.util.UUID;

public class NACConstants {

    //Logging Constants
    public static final String CUSTOMER_ID = "customerId";
    public static final String CUSTOMER_UUID = "customerUUId";
    public static final String LE_ID = "leId";
    public static final String LE_UUID = "leUUId";

    //Kafka configuration constants
    public static String NUM_OF_RETRIES = "num.of.tries";

    //Kafka Topics
    public static String NAC_ASSET_DISCOVERY_TOPIC_NAME = "nac-asset-discovery-topic-producer";
    public static String NAC_PASSIVE_SCANNER_TOPIC_NAME = "nac-passive-scanner-topic-producer";
    public static String NAC_OS_CLASSIFY_TOPIC_NAME = "nac-os-classify-topic-producer";
}
