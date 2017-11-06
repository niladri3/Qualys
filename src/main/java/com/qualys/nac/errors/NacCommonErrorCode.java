package com.qualys.nac.errors;

import com.qualys.common.code.ErrorCode;

/**
 * Created by ssuman on 5/12/2017.
 */
public class NacCommonErrorCode extends ErrorCode{
    protected NacCommonErrorCode(String errorCode, String message) {
        super(errorCode, message);
    }
    //fim-api-service
    public static NacCommonErrorCode UNABLE_TO_INDEX_MONITORING_PROFILE = new NacCommonErrorCode("1104", "Unable to index monitoring profile");



    public static NacCommonErrorCode UNABLE_TO_CREATE_MONITORING_PROFILE = new NacCommonErrorCode("1105", "Unable to create monitoring profile");
    public static NacCommonErrorCode UNABLE_TO_UPDATE_MONITORING_PROFILE = new NacCommonErrorCode("1106", "Unable to update monitoring profile");
    public static NacCommonErrorCode UNABLE_TO_DELETE_MONITORING_PROFILE = new NacCommonErrorCode("1107", "Unable to delete monitoring profile");

    public static NacCommonErrorCode UNABLE_TO_FETCH_MONITORING_PROFILE_ENTITY_BY_CUSTOMER_AND_ID = new NacCommonErrorCode("1108", "Unable to fetch monitoring profile entity by customer and id");
    public static NacCommonErrorCode UNABLE_TO_GET_MONITORING_PROFILE_FROM_ENTITY = new NacCommonErrorCode("1109", "Unable to get monitoring profile from entity");
    public static NacCommonErrorCode UNABLE_TO_FETCH_MONITORING_PROFILE = new NacCommonErrorCode("1110", "Unable to fetch monitoring profile");
    public static NacCommonErrorCode UNABLE_TO_FETCH_MONITORING_PROFILES_FOR_CUSTOMER = new NacCommonErrorCode("1111", "Unable to fetch monitoring profiles for customer");
    public static NacCommonErrorCode UNABLE_TO_FETCH_ALL_MONITORING_PROFILES_BY_CATGEORY = new NacCommonErrorCode("1112", "Unable to fetch monitoring profiles by category");
    public static NacCommonErrorCode UNABLE_TO_FETCH_ALL_MONITORING_PROFILES_BY_STATUS = new NacCommonErrorCode("1113", "Unable to fetch monitoring profiles by status");
    public static NacCommonErrorCode UNABLE_TO_UPDATE_RULES_OF_LOCKED_SYNCED_PROFILES_ON_SYSTEM_PROFILE_DELETE= new NacCommonErrorCode("1114", "Unable to update rules of locked_synced profiles on system profile delete");
    public static NacCommonErrorCode UNABLE_TO_UPDATE_STATUS_FOR_MONITORING_PROFILE = new NacCommonErrorCode("1115", "Unable to update status for monitoring profile.");
    public static NacCommonErrorCode UNABLE_TO_ADD_OR_UPDATE_RULES_TO_PROFILE= new NacCommonErrorCode("1116", "Unable to add or update rules to profile");
    public static NacCommonErrorCode UNABLE_TO_REPLICATE_RULES_FOR_LOCKED_SYNC_PROFILE= new NacCommonErrorCode("1117", "Unable to replicate rules for imported locked_sync profiles");
    public static NacCommonErrorCode UNABLE_TO_CREATE_PROFILE_HISTORY_FOR_RULE_CHANGE= new NacCommonErrorCode("1118", "Unable to create profile history for rule change");
    public static NacCommonErrorCode UNABLE_TO_DELETE_RULE_FROM_PROFILE= new NacCommonErrorCode("1119", "Unable to delete rule from profile");
    public static NacCommonErrorCode UNABLE_TO_ADD_ASSETS_TO_PROFILE= new NacCommonErrorCode("1120", "Unable to add assets to profile");
    public static NacCommonErrorCode UNABLE_TO_DELETE_ASSET_FROM_PROFILE= new NacCommonErrorCode("1121", "Unable to delete asset from profile");
    public static NacCommonErrorCode UNABLE_TO_ADD_ASSET_TAGS_TO_PROFILE= new NacCommonErrorCode("1122", "Unable to add asset tags to profile");
    public static NacCommonErrorCode UNABLE_TO_DELETE_ASSET_TAG_FROM_PROFILE= new NacCommonErrorCode("1123", "Unable to delete asset tag from profile");
    public static NacCommonErrorCode UNABLE_TO_CREATE_MONITORING_PROFILE_ELASTIC_JSON_WITH_CATEGORY = new NacCommonErrorCode("1124", "Unable to create monitoring profile elastic json with category");
    public static NacCommonErrorCode UNABLE_TO_IMPORT_SYSTEM_PROFILE = new NacCommonErrorCode("1125", "Unable to import system profile");

    public static NacCommonErrorCode UNABLE_TO_FETCH_MONITORING_PROFILE_HISTORY = new NacCommonErrorCode("1126", "Unable to fetch monitoring profile history");
    public static NacCommonErrorCode UNABLE_TO_CREATE_MONITORING_PROFILE_HISTORY = new NacCommonErrorCode("1127", "Unable to create monitoring profile history");

    public static NacCommonErrorCode UNABLE_TO_CREATE_MONITORING_PROFILE_CATEGORY = new NacCommonErrorCode("1128", "Unable to create monitoring profile category");
    public static NacCommonErrorCode UNABLE_TO_UPDATE_FIM_RULE_BY_ID = new NacCommonErrorCode("1129", "Unable to update fim rule by id");
    public static NacCommonErrorCode UNABLE_TO_FETCH_MONITORING_PROFILE_CATEGORY = new NacCommonErrorCode("1130", "Unable to fetch monitoring profile category");
    public static NacCommonErrorCode UNABLE_TO_FETCH_ALL_FIM_RULES_BY_PROFILE_ID = new NacCommonErrorCode("1131", "Unable to fetch all fim rules by profile id");
    public static NacCommonErrorCode UNABLE_TO_FETCH_RULE_IDS_FOR_PROFILE = new NacCommonErrorCode("1132", "Unable to fetch rule ids for profile");
    public static NacCommonErrorCode UNABLE_TO_DELETE_FIM_RULE = new NacCommonErrorCode("1133", "Unable to delete fim rule by id");
    public static NacCommonErrorCode ERROR_IN_UNIQUE_NAME_CHECK = new NacCommonErrorCode("1134", "Error occured while checking unique name");
    public static NacCommonErrorCode UNABLE_TO_INDEX_LINKED_MONITORING_PROFILE_ON_CATEGORY_UPDATE = new NacCommonErrorCode("1135", "Unable to index linked monitoring profile on category update");

    public static NacCommonErrorCode UNABLE_TO_CREATE_FIM_RULE_FOR_PROFILE = new NacCommonErrorCode("1136", "Unable to create fim rule for profile");
    public static NacCommonErrorCode UNABLE_TO_UPDATE_MONITORING_PROFILE_CATEGORY = new NacCommonErrorCode("1137", "Unable to update monitoring profile category");
    public static NacCommonErrorCode UNABLE_TO_FETCH_FIM_RULE_BY_ID_FOR_PROFILE = new NacCommonErrorCode("1138", "Unable to fetch fim rule by id for profile");
    public static NacCommonErrorCode UNABLE_TO_FETCH_CATEGORIES_FOR_CUSTOMER = new NacCommonErrorCode("1139", "Unable to fetch all categories for customer");
    public static NacCommonErrorCode UNABLE_TO_FETCH_DELETED_CATEGORIES_FOR_CUSTOMER = new NacCommonErrorCode("1140", "Unable to fetch all deleted categories for customer");
    public static NacCommonErrorCode UNABLE_TO_DELETE_MONITORING_PROFILE_CATEGORY = new NacCommonErrorCode("1141", "Unable to delete monitoring profile category");

    public static NacCommonErrorCode CHARACTER_LIMIT_EXCEEDED = new NacCommonErrorCode("1142", "input for {} field cannot be more than {} characters long");
    public static NacCommonErrorCode MANDATORY_FIELD_NOT_PROVIDED = new NacCommonErrorCode("1143", "{} is not provided");
    public static NacCommonErrorCode INPUT_CANNOT_BE_NULL_OR_BLANK = new NacCommonErrorCode("1144", "Input for {} cannot be null or blank");
    public static NacCommonErrorCode FIELD_CANNOT_BE_UPDATED = new NacCommonErrorCode("1145", "{} cannot be updated for existing {}");
    public static NacCommonErrorCode NULL_ID_PASSED_FOR_DELETE_1 = new NacCommonErrorCode("1146", "{} id to be deleted is null for customer id : {}");
    public static NacCommonErrorCode NULL_ID_PASSED_FOR_DELETE_2 = new NacCommonErrorCode("1147", "{} id to be deleted is null for {} with id {} for customer id : {}");
    public static NacCommonErrorCode NULL_ID_PASSED_FOR_UPDATE = new NacCommonErrorCode("1148", "{} id to be updated is null for customer id : {}");
    public static NacCommonErrorCode UNIQUE_NAME_CONFLICT_ERROR = new NacCommonErrorCode("1149", "{} with same name exists for customer id - {}");
    public static NacCommonErrorCode ENTITY_DOES_NOT_EXIST = new NacCommonErrorCode("1150", "{} with Id - {} does not exist for {} id - {}");
    public static NacCommonErrorCode CANNOT_ADD_RULE_TO_IMPORTED_PROFILE = new NacCommonErrorCode("1151", "Rules cannot be added to a profile having sync type : {}");
    public static NacCommonErrorCode CANNOT_DELETE_RULE_FROM_IMPORTED_PROFILE = new NacCommonErrorCode("1152", "Rules cannot be deleted from a profile having sync type : {} for profile id {} for customer id {} ");
    public static NacCommonErrorCode CANNOT_ACTIVATE_PROFILE_WITHOUT_RULES = new NacCommonErrorCode("1153", "profile can not be activated, It does not have any rules associated");
    public static NacCommonErrorCode PROFILE_ALREADY_HAS_SAME_STATUS = new NacCommonErrorCode("1154", "profile status can not updated, It is already having same status");
    public static NacCommonErrorCode ID_NOT_ASSOCIATED_ERROR = new NacCommonErrorCode("1155", "{} with id - {} does not belong to {} with id - {} for customer id : {}");
    public static NacCommonErrorCode INVALID_SYSTEM_PROFILE_OPERATION = new NacCommonErrorCode("1156", "{} cannot be added to system profiles");
    public static NacCommonErrorCode ACTION_NOT_SUPPORTED_FOR_SYSTEM_PROFILE = new NacCommonErrorCode("1157", "{} is not supported for System Monitoring Profile");
    public static NacCommonErrorCode SYSTEM_CATEGORY_CANNOT_BE_UPDATED = new NacCommonErrorCode("1158", "System Category cannot be updated");
    public static NacCommonErrorCode INVALID_PROFILE_ID_TO_IMPORT = new NacCommonErrorCode("1159", "Cannot import System Profile with id - {}, Either it does not exist or is Deactivated");
    public static NacCommonErrorCode INVALID_SYNCTYPE_FOR_IMPORT = new NacCommonErrorCode("1160", "Invalid sync type, valid syncType for import profile can be one of these : UNRESTRICTED, LOCKED_READONLY or LOCKED_SYNC");
    public static NacCommonErrorCode INVALID_FILTER_FORMAT = new NacCommonErrorCode("1161", "Invalid filter, Please provide filter in valid format");
    public static NacCommonErrorCode INVALID_FILTER_ATTRIBUTE_FOR_CATEGORY = new NacCommonErrorCode("1162", "Invalid filter attribute, Valid attributes are name and deleted");
    public static NacCommonErrorCode REFERENCE_EXISTS_ERROR = new NacCommonErrorCode("1163", "{} with customer id - {} and id - {} is used by one or multiple {}");
    public static NacCommonErrorCode DUPLICATE_IDS = new NacCommonErrorCode("1164", "Following Id(s) are already associated with the profile id - {}: {}");
    public static NacCommonErrorCode UPDATE_NOT_ALLOWED  = new NacCommonErrorCode("1165", "Imported profile having sync type {} or {} cannot be updated. Profile id : {}");

    public static NacCommonErrorCode CANNOT_DELETE_RULE_FROM_ACTIVATED_PROFILE_WITH_SINGLE_RULE  = new NacCommonErrorCode("1166", "Rules cannot be deleted from a activated profile associated with single rule");

    public static NacCommonErrorCode UNABLE_TO_CONVERT_TO_JSON = new NacCommonErrorCode("1169", "Unable to convert to json string");
    public static NacCommonErrorCode UNABLE_TO_CONVERT_JSON_STRING_TO_LIST = new NacCommonErrorCode("1170", "Unable to convert to json string");
    public static NacCommonErrorCode UNABLE_TO_FILTER_ATTRIBUTES_FOR_JSON_RESPONSE = new NacCommonErrorCode("1171", "Unable to filter attributes for json response");
    public static NacCommonErrorCode UNABLE_TO_CONVERT_TO_MAP = new NacCommonErrorCode("1172", "Unable to convert to map");
    public static NacCommonErrorCode MONITORING_PROFILE_COULD_NOT_BE_INDEXED = new NacCommonErrorCode("1173","Monitoring profile with id : {} could not be indexed");
    public static NacCommonErrorCode RULE_COULD_NOT_BE_CREATED = new NacCommonErrorCode("1174","Rule with following attributes could not be created  : {} ");
    public static NacCommonErrorCode UNABLE_TO_REPLICATE_RULE_WITH_ID = new NacCommonErrorCode("1175","Unable to replicate rule with id : {} ");
    public static NacCommonErrorCode ERROR_FETCHING_ASSETS_FROM_FIM_ASSETS_API = new NacCommonErrorCode("1176","Error while fetching assets from fim assets api - {}");

    public static NacCommonErrorCode UNABLE_TO_DELETE_RULES_FOR_PROFILE_ID = new NacCommonErrorCode("1181","Unable to delete rules for profile id : {} ");
    public static NacCommonErrorCode UNABLE_TO_PUBLISH_KAFKA_MESSAGE_FOR_PROFILE_UPDATE = new NacCommonErrorCode("1182","Unable to publish kafka message for profile update");
    public static NacCommonErrorCode UNABLE_TO_PUBLISH_KAFKA_MESSAGE = new NacCommonErrorCode("1183","Unable to publish kafka message");
    public static NacCommonErrorCode UNABLE_TO_PUBLISH_KAFKA_MESSAGE_FOR_RULE_DELETE = new NacCommonErrorCode("1184","Unable to publish kafka message for profile rule delete");
    public static NacCommonErrorCode UNABLE_TO_PUBLISH_KAFKA_MESSAGE_FOR_CATEGORY_NAME_UPDATE = new NacCommonErrorCode("1185","Unable to publish kafka message for category update");
    public static NacCommonErrorCode UNABLE_TO_PUBLISH_KAFKA_MESSAGE_FOR_RULE_CHANGE = new NacCommonErrorCode("1183","Unable to publish kafka message for rule add/update");


    //Agent History Service Errors
    public static NacCommonErrorCode UNABLE_TO_CREATE_AGENT_HISTORY = new NacCommonErrorCode(
            "1511", "Unable to create the agent history");
    public static NacCommonErrorCode UNABLE_TO_UPDATE_AGENT_HISTORY = new NacCommonErrorCode(
            "1512", "Unable to update the agent history");
    public static NacCommonErrorCode UNABLE_TO_GET_UNPROCESSED_AGENT_HISTORY_FOR_ACTIVATION = new NacCommonErrorCode(
            "1513", "Unable to get unprocessed agent histories for activation");
    public static NacCommonErrorCode UNABLE_TO_GET_UNPROCESSED_AGENT_HISTORY_FOR_ACTIVATION_FOR_CUSTOMER = new NacCommonErrorCode(
            "1514",
            "Unable to get unprocessed agent histories by activation for manifest scheduler run");


    public static NacCommonErrorCode UNABLE_TO_DELETE_PROFILE_HISTORY = new NacCommonErrorCode(
            "1528", "Unable to delete profile history");
    public static NacCommonErrorCode UNABLE_TO_GET_PROFILE_HISTORIES_TO_PROCESS = new NacCommonErrorCode(
            "1529",
            "Unable to get profile histories to be processed for manifest scheduler run");
    public static NacCommonErrorCode UNABLE_TO_GET_PROFILE_HISTORY_FOR_CUSTOMER = new NacCommonErrorCode(
            "1530", "Unable to get profile history for customer");

    public static NacCommonErrorCode UNABLE_TO_GET_AGENT_HISTORY_FOR_ACTIVATION = new NacCommonErrorCode(
            "1537",
            "Unable to get Agent History Entry which are for activation");

    public static NacCommonErrorCode UNABLE_TO_GET_AGENT_HISTORY_FOR_UNINSTALL = new NacCommonErrorCode(
            "1543",
            "Unable to get Agent History Entry for uninstall which are not processed");

    public static NacCommonErrorCode UNABLE_TO_GET_PROFILES_COUNT = new NacCommonErrorCode("1179", "Unable to get monitoring profiles count");
    public static NacCommonErrorCode UNABLE_TO_GET_PROFILE_IDS_BY_STATUS = new NacCommonErrorCode("1180", "Unable to get monitoring profile ids by status");

    public static NacCommonErrorCode UNABLE_TO_CREATE_MONITORING_PROFILE_DOCUMENT_NOT_INDEXED =
            new NacCommonErrorCode("1181", "Unable to create monitoring profile - document could not be indexed");

    public static NacCommonErrorCode UNABLE_TO_EXPORT_PROFILES = new NacCommonErrorCode("1182", "Unable to export user profiles");
    public static NacCommonErrorCode UNABLE_TO_IMPORT_PROFILES = new NacCommonErrorCode("1183", "Unable to import user profile. Cause : {}");
    public static NacCommonErrorCode UNABLE_TO_PARSE_JSON_FILE = new NacCommonErrorCode("1184", "Unable to parse the json file");
    public static NacCommonErrorCode CATEGORY_DOES_NOT_EXIST = new NacCommonErrorCode("1185", "Category {} doesn't exist");
    public static NacCommonErrorCode UNABLE_TO_TAKE_ACTION_FOR_MONITORING_PROFILE = new NacCommonErrorCode("1186", "Unable to {} monitoring profile");


}