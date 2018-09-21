package com.qualys.nac.error;

import com.qualys.common.code.ErrorCode;

/**
 * Created by ssuman on 5/12/2017.
 */
public class NACCommonErrorCode extends ErrorCode{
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
    public static NACCommonErrorCode ASSET_MERGES_CANNOT_BE_NULL = new NACCommonErrorCode("112106", "Invalid input - AssetMerges cannot be null or empty.");
    public static NACCommonErrorCode ASSET_MERGE_PAYLOAD_CANNOT_BE_NULL = new NACCommonErrorCode("112107", "Invalid input - Asset Merge Payload cannot be null or empty.");
    public static NACCommonErrorCode WEBSOCKET_ACK_CANNOT_BE_NULL = new NACCommonErrorCode("112108", "Invalid input - Ack Message cannot be null or empty.");
    public static NACCommonErrorCode WEBSOCKET_PAYLOAD_CANNOT_BE_NULL = new NACCommonErrorCode("112109", "Invalid input - Payload cannot be null or empty.");
    public static NACCommonErrorCode ASSET_DATA_INCONSISTENT_STATE = new NACCommonErrorCode("1110",
            "Asset discovery data is in inconsistent state, on topic: {} for key: {}, payload: {}, ErrorMessage:{}");
    public static NACCommonErrorCode UNABLE_TO_PROCESS_ASSET_PAYLOAD = new NACCommonErrorCode("1111",
            "Unable to process Asset payload on topic:{} for key: {} payload: {} ErrorMessage:{}");
    public static NACCommonErrorCode UNKNOWN_ERROR_PROCESSING_ASSET_PAYLOAD = new NACCommonErrorCode("1112",
            "There was some unknown error while processing asset payload on topic:{} for fragment key: {} payload: {} ErrorMessage: {}");
    public static NACCommonErrorCode POTENTIAL_BUG = new NACCommonErrorCode("1113", "This seems like bug in the code process:{}");

    public static String INTERNAL_SERVER_ERROR = "Internal Server Error.";
    /*************************************************************************
     * JSON processing Exceptions starts here [112000-112100]
     *************************************************************************/
    public static NACCommonErrorCode UNABLE_TO_CONVERT_TO_JSON = new NACCommonErrorCode("112000", "Unable to convert to json string");
    public static NACCommonErrorCode UNABLE_TO_CONVERT_JSON_STRING_TO_LIST = new NACCommonErrorCode("112001", "Unable to convert json string to list");
    public static NACCommonErrorCode UNABLE_TO_FILTER_ATTRIBUTES_FOR_JSON_RESPONSE = new NACCommonErrorCode("112002", "Unable to filter attributes for json response");
    public static NACCommonErrorCode UNABLE_TO_CONVERT_TO_MAP = new NACCommonErrorCode("112003", "Unable to convert to map");
    public static NACCommonErrorCode UNABLE_TO_PARSE_JSON_FILE = new NACCommonErrorCode("112004", "Unable to parse the json file");
    public static NACCommonErrorCode UNABLE_TO_PARSE_JSON = new NACCommonErrorCode("112005", "Unable to parse the json");
    public static NACCommonErrorCode UNABLE_TO_DESERIALIZE_MESSAGE = new NACCommonErrorCode("112006", "Unable to deserialize the message");

    /*************************************************************************
     * Service Exceptions starts here [112201-112300]
     *************************************************************************/
    public static NACCommonErrorCode UNABLE_TO_PUBLISH_KAFKA_MESSAGE = new NACCommonErrorCode("112201", "Unable to publish kafka message");
    public static NACCommonErrorCode ASSET_DATA_CAN_NOT_BE_NULL = new NACCommonErrorCode("112202", "No asset data to publish to Kafka.");
    public static NACCommonErrorCode LEID_CANNOT_BE_NULL_IN_ASSET_DISCOVERY_PAYLOAD = new NACCommonErrorCode("112203",
            "No Scanner ID provided in asset-discovery payload, can't publish to Kafka.");
    public static NACCommonErrorCode LEID_CANNOT_BE_NULL_IN_TRAFFIC_PAYLOAD = new NACCommonErrorCode("112204",
            "No Scanner ID provided in traffic payload, can't publish to Kafka.");
    public static NACCommonErrorCode CUSTOMERUUID_CANNOT_BE_NULL_IN_ASSET_DISCOVERY_PAYLOAD = new NACCommonErrorCode("112205",
            "No Customer ID provided in asset-discovery payload, can't publish to Kafka.");
    public static NACCommonErrorCode CUSTOMERUUID_CANNOT_BE_NULL_IN_TRAFFIC_PAYLOAD = new NACCommonErrorCode("112206",
            "No Customer ID provided in traffic payload, can't publish to Kafka.");
    public static NACCommonErrorCode SCANNER_ID_NOT_PROVIDED = new NACCommonErrorCode("112207",
            "Invalid input - Passive Scanner id is not provided.");
    public static NACCommonErrorCode CUSTOMER_UUID_NOT_PROVIDED = new NACCommonErrorCode("112208",
            "Invalid input - CustomerUuid is not provided.");
    public static NACCommonErrorCode CUSTOMER_UUID_NOT_FOUND = new NACCommonErrorCode("112209", "" +
            "The given customerUuid is not found.");
    public static NACCommonErrorCode LEASSETID_CAN_NOT_BE_NULL = new NACCommonErrorCode("1210",
            "Invalid input - leAssetId is not provided.");
    public static NACCommonErrorCode ASSETS_CAN_NOT_BE_NULL = new NACCommonErrorCode("1211",
            "Invalid input - List of Assets in AssetPayload can't not be null.");
    public static NACCommonErrorCode ASSETUUID_CAN_NOT_BE_NULL = new NACCommonErrorCode("1212",
            "Invalid input - assetUuid can't be null.");

    /*************************************************************************
     * Elastic Search Error Codes start here [5001 - ]
     *************************************************************************/
    public static NACCommonErrorCode UNABLE_TO_WRITE_TO_ELASTICSEARCH = new NACCommonErrorCode("5001", "Unable to write to Elasticsearch");
    public static NACCommonErrorCode UNABLE_TO_READ_FROM_ELASTICSEARCH = new NACCommonErrorCode("5002", "Unable to read from Elasticsearch");
    public static NACCommonErrorCode ELASTICSEARCH_NODE_NOT_AVAILABLE = new NACCommonErrorCode("5003", "Elasticsearch node not available");
    public static NACCommonErrorCode ELASTICSEARCH_CONFIGURATION_IS_NOT_CORRECT = new NACCommonErrorCode("5004", "Elasticsearch configuration is not correct");
}