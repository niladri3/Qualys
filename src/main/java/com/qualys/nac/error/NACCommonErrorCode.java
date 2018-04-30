package com.qualys.nac.error;

import com.qualys.common.code.ErrorCode;

/**
 * Created by ssuman on 5/12/2017.
 */
public class NACCommonErrorCode extends ErrorCode{
    protected NACCommonErrorCode(String errorCode, String message) {
        super(errorCode, message);
    }

    public static NACCommonErrorCode INPUT_CANNOT_BE_NULL_OR_BLANK = new NACCommonErrorCode("1144", "Input for {} cannot be null or blank");
    public static NACCommonErrorCode ASSET_DISCOVERY_PAYLOAD_CANNOT_BE_NULL = new NACCommonErrorCode("1145",
            "No Scanner ID and asset data to publish to Kafka.");
    public static NACCommonErrorCode LEID_CANNOT_BE_NULL = new NACCommonErrorCode("1146",
            "No Scanner ID provided in asset-discovery payload, can't publish to Kafka.");
    public static NACCommonErrorCode ASSET_DATA_CAN_NOT_BE_NULL = new NACCommonErrorCode("1147","No asset data to publish to Kafka.");



    public static NACCommonErrorCode UNABLE_TO_CONVERT_TO_JSON = new NACCommonErrorCode("1169", "Unable to convert to json string");
    public static NACCommonErrorCode UNABLE_TO_CONVERT_JSON_STRING_TO_LIST = new NACCommonErrorCode("1170", "Unable to convert to json string");
    public static NACCommonErrorCode UNABLE_TO_FILTER_ATTRIBUTES_FOR_JSON_RESPONSE = new NACCommonErrorCode("1171", "Unable to filter attributes for json response");
    public static NACCommonErrorCode UNABLE_TO_CONVERT_TO_MAP = new NACCommonErrorCode("1172", "Unable to convert to map");



    public static NACCommonErrorCode UNABLE_TO_PUBLISH_KAFKA_MESSAGE = new NACCommonErrorCode("1183","Unable to publish kafka message");
    public static NACCommonErrorCode UNABLE_TO_PARSE_JSON_FILE = new NACCommonErrorCode("1184", "Unable to parse the json file");
    public static NACCommonErrorCode UNABLE_TO_PARSE_JSON = new NACCommonErrorCode("1191", "Unable to parse the json");
}