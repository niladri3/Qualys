package com.qualys.nac.util;

import java.util.UUID;

public class NACConstants {

    //Logging Constants
    public static final String CUSTOMER_ID = "customerId";
    public static final String CUSTOMER_UUID = "customerUUId";
    public static final String LE_ID = "leId";
    public static final String LE_UUID = "leUUId";

    public static final String CertificateDataKey = "certificateDataKey";
    public static final String CertificateDataPayload = "certificateDataPayload";

    //Serialization
    public static final String LZMA = "lzma";
    public static final String XZ = "xz";

    //Fim Rule Service Constants
    public static String ID = "id";
    public static String PROFILE_ID = "profileid";
    public static String PROFILE_NAME = "name";
    public static String PROFILE_TYPE_COL = "type";
    public static String TITLE = "title";
    public static String CATEGORY_ID = "categoryid";
    public static String CATEGORY = "category";

    public static String RULES = "rules";
    public static String RULE_ID = "id";
    public static String TYPE = "type";
    public static String RULE_TYPE = "type";
    public static String RULE = "rule";
    public static String RULE_SEVERITY = "severity";
    public static String RULE_IMAGE_PATH = "imagePath";
    public static String RULE_DESCRIPTION = "description";

    //Kafka configuration constants
    public static String NUM_OF_RETRIES = "num.of.tries";

    public static int ESTIMATED_AGENT_PAYLOAD_SIZE = 100 * 1024;

    public static int ESTIMATED_STAGING_PAYLOAD_SIZE = 10 * 1024;;

    //Kafka Topics
    public static String NAC_ASSET_DISCOVERY_TOPIC_NAME = "nac-asset-discovery-topic-producer";
    public static String NAC_LE_COMMUNICATION_TOPIC_NAME = "nac-le-communication-topic-producer";
    public static String NAC_PASSIVE_SCANNER_TOPIC_NAME = "nac-passive-scanner-topic-producer";
    public static String NAC_OS_CLASSIFY_TOPIC_NAME = "nac-os-classify-topic-producer";

    //AssetData Service constants
    public static final String CUSTOMER_STRING = "customerUuId";
    public static final String AGENT_STRING = "agentId";
    public static final String COLON_STRING = ":";
    public static final String AND_STRING = "AND";
    public static final String WHITE_SPACE_STRING = " ";
    public static final String ACTIVATED_FOR_MODULES_STRING = "activatedForModules";
    public static final String PENDING_ACTIVATION_FOR_MODULES = "pendingActivationForModules";
    public static final String FIM_MODULE_STRING = "FIM";
    public static final String OR_STRING = "OR";
    public static final String TRACKING_METHOD_STRING = "trackingMethod";
    public static final String QAGENT_STRING = "QAGENT";

    public static String DIRECTORY_PREFIX = "Directory_";
    public static String FILE_PREFIX = "File_";

    public static final UUID QUALYS_CUSTOMER_ID = new UUID(0, 0);

    public static String DESERIALIZATION_ERROR = "Unable to deserialize agent payload";
    public static String AGENT_PAYLOAD_NUM_EVENTS = "Agent payload having {} events";
    public static String SPLIT_NUM_EVENTS = "Split and produced {} events";

    public static String STAGING_RULE_CACHE = "Getting rules from cache";
    public static String STAGING_RULE_FETCH_DB = "Fetching rules from database";
    public static String STAGING_SAVE_EVENT_ENTITY = "Creating fim entity from payload";
    public static String STAGING_INVALID_RULE = "CustomerId: %s AgentId: %s event cannot be processed due to invalid RuleId: %s";
    public static String STAGING_PROFILE_INFO = "Setting Profile information in fim entity.";
    public static String STAGING_ACTOR_INFO_MISSING = "Actor information is missing in payload for event action: {} type: {}";

    //fim-api-service constants
    public static String REQUEST_ID = "requestId";
    public static String INPUT_PARAMETERS = "inputParams";

    public static String NAME_STRING = "name";
    public static String CUSTOMER_ID_STRING = "customer id";
    public static String CUSTOMER= "customer";
    public static String PROFILE_ID_STRING = "profile id";
    public static String PROFILE_TYPE = "profile type";
    public static String PROFILE_CATEGORY = "profile category";
    public static String CATEGORY_NAME = "category name";
    public static String PROFILE_CATEGORY_ID = "profile category id";
    public static String INCOMING_PROFILE_CATEGORY_PAYLOAD="Incoming Profile Category Payload: {}";

    public static String MONITORING_PROFILE = "monitoring profile";
    public static String CATEGORY_STRING = "category";
    public static String SYSTEM_PROFILE_STRING = "system profile ";
    public static String PROFILE_STRING= "profile";
    public static String INCOMING_MONITORING_PROFILE_PAYLOAD="Incoming Monitoring Profile Payload: {}";
    public static String INCOMING_ASSET_PAYLOAD= "Incoming Payload for Rule : {}";
    public static String INCOMING_ASSET_TAG_PAYLOAD= "Incoming Payload for Rule : {}";
    public static String INCOMING_RULE_PAYLOAD= "Incoming Payload for Rule : {}";
    public static String IMPORT_MONITORING_PROFILE_PAYLOAD="Incoming Monitoring Profile Payload: {}";
    public static String MONITORING_PROFILE_HISTORY_ENTITY= "Monitoring Profile History Entity";
    public static String INDEXING_PROFILE_WITH_ID = "Indexing monitoring profile with id : {}";
    public static String CREATING_FIM_RULE_WITH_ID = "Creating fim rule with id : {}";
    public static String REPLICATING_RULE_WITH_ID = "Replicating rule with id : {} for profile id : {} ";
    public static String RULE_REPLICATED = "Rule replicated. System Profile rule id : {}, replicated rule id : {} , Imported Profile id : {} ";

    public static String ASSET = "asset";
    public static String ASSET_TAG_IDS_FOR_PROFILE = "assetTagIdsForProfile";
    public static String ASSET_IDS_FOR_PROFILE = "assetIdsForProfile";
    public static String ASSET_TAG= "asset Tag";

    public static String SYSTEM_PROFILE_ID = "systemProfileId";

    public static String OS_WINDOWS = "windows";
    public static String OS_LINUX = "linux";
    public static String OS_MAC = "mac";

    public static String ES_ASSET = "asset";
    public static String ES_AGENTID = "agentId";
    public static String ES_ACTION = "action";
    public static String ES_DATETIME = "dateTime";

    public static final String COPY_SUFFIX = " - Copy";



}
