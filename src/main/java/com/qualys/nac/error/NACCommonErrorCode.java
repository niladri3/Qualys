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
    public static NACCommonErrorCode WEBSOCKET_ACK_CANNOT_BE_NULL = new NACCommonErrorCode("112103", "Invalid input - Ack Message cannot be null or empty.");
    public static NACCommonErrorCode WEBSOCKET_PAYLOAD_CANNOT_BE_NULL = new NACCommonErrorCode("112104", "Invalid input - Payload cannot be null or empty.");
    public static NACCommonErrorCode NO_IP_RELEASE_MESSAGES_PROVIDED = new NACCommonErrorCode("112105", "No list of IPs to release is provided from sensor {}");
    public static NACCommonErrorCode IP_RELEASE_TIMESTAMP_NOT_PROVIDED = new NACCommonErrorCode("112106", "No timestamp provided in IP Release message from sensor {}");
    public static NACCommonErrorCode UNABLE_TO_COMMIT_DATA_TO_KAFKA = new NACCommonErrorCode("112107", "Unable to commit the {} data on topic: {} consumerRecordList: {}, size: {} ,thread : {}, ErrorMessage: ");
    public static NACCommonErrorCode TOTAL_TIME_TAKEN_BY_CONSUMER_GREATER_THAN_MAX_CONFIGURED_BATCH_PROCESSING_TIME
            = new NACCommonErrorCode("112108", "Time taken by the consumer greater than max configured batch processing time for thread :{} " +
            "to commit the batch of size :{} is :{} millis and batch:{}");
    public static NACCommonErrorCode ERROR_MESSAGE = new NACCommonErrorCode("112109", "Message : {}");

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
            "No Sensor ID provided in asset-discovery payload, can't publish to Kafka.");
    public static NACCommonErrorCode CUSTOMERUUID_CANNOT_BE_NULL_IN_ASSET_DISCOVERY_PAYLOAD = new NACCommonErrorCode("112203",
            "No Customer ID provided in asset-discovery payload, can't publish to Kafka.");
    public static NACCommonErrorCode SCANNER_ID_NOT_PROVIDED = new NACCommonErrorCode("112204",
            "Invalid input - Passive Sensor id is not provided.");
    public static NACCommonErrorCode CUSTOMER_UUID_NOT_PROVIDED = new NACCommonErrorCode("112205",
            "Invalid input - CustomerUuid is not provided.");
    public static NACCommonErrorCode CUSTOMER_UUID_NOT_FOUND = new NACCommonErrorCode("112206",
            "The given customerUuid: {} is not found.");
    public static NACCommonErrorCode LEASSETID_CAN_NOT_BE_NULL = new NACCommonErrorCode("112207",
            "Invalid input - leAssetId is not provided.");
    public static NACCommonErrorCode ASSETUUID_CAN_NOT_BE_NULL = new NACCommonErrorCode("112208",
            "Invalid input - assetUuid can't be null.");
    public static NACCommonErrorCode ACTIVATION_CODE_CAN_NOT_BE_NULL = new NACCommonErrorCode("112209",
            "Invalid input - Activation code can not be null or empty.");
    public static NACCommonErrorCode REDIS_OPERATION_FAILED = new NACCommonErrorCode("112210",
            "Unable to cache the data from topic:{} for key:{} payload:{}, ErrorMessage:{}");
    public static NACCommonErrorCode POTENTIAL_BUG = new NACCommonErrorCode("112211",
            "This seems like bug in the code process. ErrorMessage: {}");
    public static NACCommonErrorCode SCANNER_API_PASSWORD_CAN_NOT_BE_NULL = new NACCommonErrorCode("112212",
            "API Password can't be null or blank.");
    public static NACCommonErrorCode DATA_IN_INCONSISTENT_STATE = new NACCommonErrorCode("112213",
            "{} is in inconsistent state on topic:{} for key:{} payload:{}, ErrorMessage:{}");
    public static NACCommonErrorCode UNABLE_TO_PROCESS_DATA = new NACCommonErrorCode("112214",
            "Unable to process the {} data on topic: {} for key: {} payload: {}, ErrorMessage: {}");
    public static NACCommonErrorCode DATA_VALIDATION_ERROR = new NACCommonErrorCode("112215",
            "Unable to save the {} data in the Cassandra DB  , Error message {}");
    public static NACCommonErrorCode FAILED_TO_CLOSE_GRAPHITE_TIMER_CONTEXT = new NACCommonErrorCode("112216",
            "Failed to close Graphite Timer, Error message: {}");
    public static NACCommonErrorCode INVALID_IP_ADDRESS = new NACCommonErrorCode("112217",
            "Ip address/range {} is invalid.");
    public static NACCommonErrorCode INVALID_IP_RANGE = new NACCommonErrorCode("112218",
            "Starting IP :{} cannot be greater than end ip :{} in an IP Range.");
    public static NACCommonErrorCode INVALID_CIDR = new NACCommonErrorCode("112219",
            "Please check CIDR number. CIDR for IPv4 cannot be less than /{} and greater than /32. CIDR for IPv6 cannot be less than /1 and greater than /128");
    public static NACCommonErrorCode CEPH_READ_EXCEPTION = new NACCommonErrorCode("112220", "Unable to read from CEPH , message :{}, error :{}");
    public static NACCommonErrorCode CEPH_WRITE_EXCEPTION = new NACCommonErrorCode("112221", "Unable to write to CEPH , message :{}, error : {}");

    public static NACCommonErrorCode ERROR_PARSING_XML = new NACCommonErrorCode("112222",
            "Error in parsing xml : {}. Exception is : {}");


    public static NACCommonErrorCode INVALID_XML_NETWORK_RANGE_DATA = new NACCommonErrorCode("112223",
            "XML : {} in dynamic tag rule from network tag is invalid. Error is : {}");

    public static NACCommonErrorCode UNABLE_TO_PROCESS =
            new NACCommonErrorCode("112224", "Unable to process {}. Error: {}");

    public static NACCommonErrorCode REDIS_READ_EXCEPTION = new NACCommonErrorCode("112225", "Unable to read from Redis for Key : {}. Exception : {}");
    public static NACCommonErrorCode REDIS_WRITE_EXCEPTION = new NACCommonErrorCode("112226", "Unable to write into Redis for Key : {}. Exception : {}");

    public static NACCommonErrorCode OPERATION_FAILED_ERROR = new NACCommonErrorCode("112227", "Operation failed. Internal Server Error.");


    public static NACCommonErrorCode INVALID_MAC_ADDRESS = new NACCommonErrorCode("112228",
            "MAC address {} is invalid.");

    public static NACCommonErrorCode ASSETID_CAN_NOT_BE_NULL = new NACCommonErrorCode("112229",
            "Invalid input - assetId is not provided.");

    public static NACCommonErrorCode BUCKET_DOES_NOT_EXIST = new NACCommonErrorCode("112230",
            "Bucket {} does not exist in masif.");

    public static NACCommonErrorCode INVALID_DOMAIN_NAMES = new NACCommonErrorCode("112231",
            "Domain names {} are invalid. Please provide valid domain names.");
    public static NACCommonErrorCode IO_EXCEPTION = new NACCommonErrorCode("112232", "IO exception while performing {} operation. Exception is {}.");

    public static NACCommonErrorCode DUPLICATE_DATA = new NACCommonErrorCode("112233",
            "Duplicate value found for {}. Please provide unique value.");

    public static NACCommonErrorCode UNABLE_TO_READ_FROM_ORACLE_DB = new NACCommonErrorCode("112234",
            "Could not read data from oracle db. Message :{}, Error message: {}");

    public static NACCommonErrorCode UNABLE_TO_UPDATE_ORACLE_DB = new NACCommonErrorCode("112235",
            "Could not write data to oracle db.Message :{}, Error Message: {}");

    public static NACCommonErrorCode LINK_LOCAL_IPV6 = new NACCommonErrorCode("112236",
            "Configuring Link Local {} in this placeholder is not supported.");

}