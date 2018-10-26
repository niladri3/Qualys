package com.qualys.nac.error;

import com.qualys.common.code.ErrorCode;

/**
 * Created by ssuman on 5/12/2017.
 */
public class NACCommonErrorCode extends ErrorCode {
    protected NACCommonErrorCode(String errorCode, String message) {
        super(errorCode, message);
    }

    /*************************************************************************
     * REST END Point or Topic Processor Exceptions STARTS Here [112101 - 112200]
     *************************************************************************/
    public static NACCommonErrorCode INPUT_CANNOT_BE_NULL_OR_BLANK = new NACCommonErrorCode("112101", "Input for {} cannot be null or blank");
    public static NACCommonErrorCode ASSET_DISCOVERY_PAYLOAD_CANNOT_BE_NULL = new NACCommonErrorCode("112102", "Invalid input - Asset Discovery Payload cannot be null or empty.");
    public static NACCommonErrorCode ASSET_DISCOVERIES_CANNOT_BE_NULL = new NACCommonErrorCode("112103", "Invalid input - AssetDiscoveries cannot be null or empty.");
    public static NACCommonErrorCode TRAFFIC_PAYLOAD_CANNOT_BE_NULL = new NACCommonErrorCode("112104", "Invalid input - Traffic Payload cannot be null or empty.");
    public static NACCommonErrorCode TRAFFIC_FLOWS_CANNOT_BE_NULL = new NACCommonErrorCode("112105", "Invalid input - TrafficFlows cannot be null or empty.");
    public static NACCommonErrorCode WEBSOCKET_ACK_CANNOT_BE_NULL = new NACCommonErrorCode("112106", "Invalid input - Ack Message cannot be null or empty.");
    public static NACCommonErrorCode WEBSOCKET_PAYLOAD_CANNOT_BE_NULL = new NACCommonErrorCode("112107", "Invalid input - Payload cannot be null or empty.");
    public static NACCommonErrorCode NO_IP_RELEASE_MESSAGES_PROVIDED = new NACCommonErrorCode("112108", "No list of IPs to release is provided from scanner {}");
    public static NACCommonErrorCode IP_RELEASE_TIMESTAMP_NOT_PROVIDED = new NACCommonErrorCode("112109", "No timestamp provided in IP Release message from scanner {}");

    public static String INTERNAL_SERVER_ERROR = "Internal Server Error.";
    /*************************************************************************
     * JSON processing Exceptions starts here [112000-112100]
     *************************************************************************/
    public static NACCommonErrorCode UNABLE_TO_CONVERT_TO_JSON = new NACCommonErrorCode("112001", "Unable to convert to json string");
    public static NACCommonErrorCode UNABLE_TO_CONVERT_JSON_STRING_TO_LIST = new NACCommonErrorCode("112002", "Unable to convert json string to list");
    public static NACCommonErrorCode UNABLE_TO_FILTER_ATTRIBUTES_FOR_JSON_RESPONSE = new NACCommonErrorCode("112003", "Unable to filter attributes for json response");
    public static NACCommonErrorCode UNABLE_TO_CONVERT_TO_MAP = new NACCommonErrorCode("112004", "Unable to convert to map");
    public static NACCommonErrorCode UNABLE_TO_PARSE_JSON_FILE = new NACCommonErrorCode("112005", "Unable to parse the json file");
    public static NACCommonErrorCode UNABLE_TO_PARSE_JSON = new NACCommonErrorCode("112006", "Unable to parse the json");
    public static NACCommonErrorCode UNABLE_TO_DESERIALIZE_MESSAGE = new NACCommonErrorCode("112007", "Unable to deserialize the message");

    /*************************************************************************
     * Service Exceptions starts here [112201-112300]
     *************************************************************************/
    public static NACCommonErrorCode ASSET_DATA_CAN_NOT_BE_NULL = new NACCommonErrorCode("112201", "No asset data to publish to Kafka.");
    public static NACCommonErrorCode LEID_CANNOT_BE_NULL_IN_ASSET_DISCOVERY_PAYLOAD = new NACCommonErrorCode("112202",
            "No Scanner ID provided in asset-discovery payload, can't publish to Kafka.");
    public static NACCommonErrorCode LEID_CANNOT_BE_NULL_IN_TRAFFIC_PAYLOAD = new NACCommonErrorCode("112203",
            "No Scanner ID provided in traffic payload, can't publish to Kafka.");
    public static NACCommonErrorCode CUSTOMERUUID_CANNOT_BE_NULL_IN_ASSET_DISCOVERY_PAYLOAD = new NACCommonErrorCode("112204",
            "No Customer ID provided in asset-discovery payload, can't publish to Kafka.");
    public static NACCommonErrorCode CUSTOMERUUID_CANNOT_BE_NULL_IN_TRAFFIC_PAYLOAD = new NACCommonErrorCode("112205",
            "No Customer ID provided in traffic payload, can't publish to Kafka.");
    public static NACCommonErrorCode SCANNER_ID_NOT_PROVIDED = new NACCommonErrorCode("112206",
            "Invalid input - Passive Scanner id is not provided.");
    public static NACCommonErrorCode CUSTOMER_UUID_NOT_PROVIDED = new NACCommonErrorCode("112207",
            "Invalid input - CustomerUuid is not provided.");
    public static NACCommonErrorCode CUSTOMER_UUID_NOT_FOUND = new NACCommonErrorCode("112208",
            "The given customerUuid is not found.");
    public static NACCommonErrorCode LEASSETID_CAN_NOT_BE_NULL = new NACCommonErrorCode("112209",
            "Invalid input - leAssetIdList is not provided.");
    public static NACCommonErrorCode ASSETUUID_CAN_NOT_BE_NULL = new NACCommonErrorCode("112210",
            "Invalid input - assetUuid can't be null.");
    public static NACCommonErrorCode ACTIVATION_CODE_CAN_NOT_BE_NULL = new NACCommonErrorCode("112211",
            "Invalid input - Activation code can not be null or empty.");
    public static NACCommonErrorCode REDIS_OPERATION_FAILED = new NACCommonErrorCode("112212",
            "Unable to cache the data from topic:{} for key:{} payload:{}, ErrorMessage:{}");
    public static NACCommonErrorCode POTENTIAL_BUG = new NACCommonErrorCode("112213",
            "This seems like bug in the code process. ErrorMessage: {}");
    public static NACCommonErrorCode SCANNER_API_PASSWORD_CAN_NOT_BE_NULL = new NACCommonErrorCode("112214",
            "API Password can't be null or blank.");
    public static NACCommonErrorCode DATA_IN_INCONSISTENT_STATE = new NACCommonErrorCode("112215",
            "{} is in inconsistent state on topic:{} for key:{} payload:{}, ErrorMessage:{}");
    public static NACCommonErrorCode UNABLE_TO_PROCESS_DATA = new NACCommonErrorCode("112216",
            "Unable to process the {} data on topic: {} for key: {} payload: {}, ErrorMessage: {}");
    public static NACCommonErrorCode DATA_VALIDATION_ERROR = new NACCommonErrorCode("112217",
            "Unable to save the {} data in the Cassandra DB  , Error message {}");

    /*************************************************************************
     * Elastic Search Error Codes start here [5001 - ]
     *************************************************************************/
    public static NACCommonErrorCode UNABLE_TO_WRITE_TO_ELASTICSEARCH = new NACCommonErrorCode("5001", "Unable to write to Elasticsearch");
    public static NACCommonErrorCode UNABLE_TO_READ_FROM_ELASTICSEARCH = new NACCommonErrorCode("5002", "Unable to read from Elasticsearch");
    public static NACCommonErrorCode ELASTICSEARCH_NODE_NOT_AVAILABLE = new NACCommonErrorCode("5003", "Elasticsearch node not available");
    public static NACCommonErrorCode ELASTICSEARCH_CONFIGURATION_IS_NOT_CORRECT = new NACCommonErrorCode("5004", "Elasticsearch configuration is not correct");
}