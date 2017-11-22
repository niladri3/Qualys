package com.qualys.nac.error;

import com.qualys.common.code.ErrorCode;

/**
 * Created by ssuman on 5/12/2017.
 */
public class NACCommonErrorCode extends ErrorCode{
    protected NACCommonErrorCode(String errorCode, String message) {
        super(errorCode, message);
    }
    //fim-api-service
    public static NACCommonErrorCode UNABLE_TO_INDEX_MONITORING_PROFILE = new NACCommonErrorCode("1104", "Unable to index monitoring profile");



    public static NACCommonErrorCode UNABLE_TO_CREATE_MONITORING_PROFILE = new NACCommonErrorCode("1105", "Unable to create monitoring profile");
    public static NACCommonErrorCode UNABLE_TO_UPDATE_MONITORING_PROFILE = new NACCommonErrorCode("1106", "Unable to update monitoring profile");
    public static NACCommonErrorCode UNABLE_TO_DELETE_MONITORING_PROFILE = new NACCommonErrorCode("1107", "Unable to delete monitoring profile");

    public static NACCommonErrorCode UNABLE_TO_FETCH_MONITORING_PROFILE_ENTITY_BY_CUSTOMER_AND_ID = new NACCommonErrorCode("1108", "Unable to fetch monitoring profile entity by customer and id");
    public static NACCommonErrorCode UNABLE_TO_GET_MONITORING_PROFILE_FROM_ENTITY = new NACCommonErrorCode("1109", "Unable to get monitoring profile from entity");
    public static NACCommonErrorCode UNABLE_TO_FETCH_MONITORING_PROFILE = new NACCommonErrorCode("1110", "Unable to fetch monitoring profile");
    public static NACCommonErrorCode UNABLE_TO_FETCH_MONITORING_PROFILES_FOR_CUSTOMER = new NACCommonErrorCode("1111", "Unable to fetch monitoring profiles for customer");
    public static NACCommonErrorCode UNABLE_TO_FETCH_ALL_MONITORING_PROFILES_BY_CATGEORY = new NACCommonErrorCode("1112", "Unable to fetch monitoring profiles by category");
    public static NACCommonErrorCode UNABLE_TO_FETCH_ALL_MONITORING_PROFILES_BY_STATUS = new NACCommonErrorCode("1113", "Unable to fetch monitoring profiles by status");
    public static NACCommonErrorCode UNABLE_TO_UPDATE_RULES_OF_LOCKED_SYNCED_PROFILES_ON_SYSTEM_PROFILE_DELETE= new NACCommonErrorCode("1114", "Unable to update rules of locked_synced profiles on system profile delete");
    public static NACCommonErrorCode UNABLE_TO_UPDATE_STATUS_FOR_MONITORING_PROFILE = new NACCommonErrorCode("1115", "Unable to update status for monitoring profile.");
    public static NACCommonErrorCode UNABLE_TO_ADD_OR_UPDATE_RULES_TO_PROFILE= new NACCommonErrorCode("1116", "Unable to add or update rules to profile");
    public static NACCommonErrorCode UNABLE_TO_REPLICATE_RULES_FOR_LOCKED_SYNC_PROFILE= new NACCommonErrorCode("1117", "Unable to replicate rules for imported locked_sync profiles");
    public static NACCommonErrorCode UNABLE_TO_CREATE_PROFILE_HISTORY_FOR_RULE_CHANGE= new NACCommonErrorCode("1118", "Unable to create profile history for rule change");
    public static NACCommonErrorCode UNABLE_TO_DELETE_RULE_FROM_PROFILE= new NACCommonErrorCode("1119", "Unable to delete rule from profile");
    public static NACCommonErrorCode UNABLE_TO_ADD_ASSETS_TO_PROFILE= new NACCommonErrorCode("1120", "Unable to add assets to profile");
    public static NACCommonErrorCode UNABLE_TO_DELETE_ASSET_FROM_PROFILE= new NACCommonErrorCode("1121", "Unable to delete asset from profile");
    public static NACCommonErrorCode UNABLE_TO_ADD_ASSET_TAGS_TO_PROFILE= new NACCommonErrorCode("1122", "Unable to add asset tags to profile");
    public static NACCommonErrorCode UNABLE_TO_DELETE_ASSET_TAG_FROM_PROFILE= new NACCommonErrorCode("1123", "Unable to delete asset tag from profile");
    public static NACCommonErrorCode UNABLE_TO_CREATE_MONITORING_PROFILE_ELASTIC_JSON_WITH_CATEGORY = new NACCommonErrorCode("1124", "Unable to create monitoring profile elastic json with category");
    public static NACCommonErrorCode UNABLE_TO_IMPORT_SYSTEM_PROFILE = new NACCommonErrorCode("1125", "Unable to import system profile");

    public static NACCommonErrorCode UNABLE_TO_FETCH_MONITORING_PROFILE_HISTORY = new NACCommonErrorCode("1126", "Unable to fetch monitoring profile history");
    public static NACCommonErrorCode UNABLE_TO_CREATE_MONITORING_PROFILE_HISTORY = new NACCommonErrorCode("1127", "Unable to create monitoring profile history");

    public static NACCommonErrorCode UNABLE_TO_CREATE_MONITORING_PROFILE_CATEGORY = new NACCommonErrorCode("1128", "Unable to create monitoring profile category");
    public static NACCommonErrorCode UNABLE_TO_UPDATE_FIM_RULE_BY_ID = new NACCommonErrorCode("1129", "Unable to update fim rule by id");
    public static NACCommonErrorCode UNABLE_TO_FETCH_MONITORING_PROFILE_CATEGORY = new NACCommonErrorCode("1130", "Unable to fetch monitoring profile category");
    public static NACCommonErrorCode UNABLE_TO_FETCH_ALL_FIM_RULES_BY_PROFILE_ID = new NACCommonErrorCode("1131", "Unable to fetch all fim rules by profile id");
    public static NACCommonErrorCode UNABLE_TO_FETCH_RULE_IDS_FOR_PROFILE = new NACCommonErrorCode("1132", "Unable to fetch rule ids for profile");
    public static NACCommonErrorCode UNABLE_TO_DELETE_FIM_RULE = new NACCommonErrorCode("1133", "Unable to delete fim rule by id");
    public static NACCommonErrorCode ERROR_IN_UNIQUE_NAME_CHECK = new NACCommonErrorCode("1134", "Error occured while checking unique name");
    public static NACCommonErrorCode UNABLE_TO_INDEX_LINKED_MONITORING_PROFILE_ON_CATEGORY_UPDATE = new NACCommonErrorCode("1135", "Unable to index linked monitoring profile on category update");

    public static NACCommonErrorCode UNABLE_TO_CREATE_FIM_RULE_FOR_PROFILE = new NACCommonErrorCode("1136", "Unable to create fim rule for profile");
    public static NACCommonErrorCode UNABLE_TO_UPDATE_MONITORING_PROFILE_CATEGORY = new NACCommonErrorCode("1137", "Unable to update monitoring profile category");
    public static NACCommonErrorCode UNABLE_TO_FETCH_FIM_RULE_BY_ID_FOR_PROFILE = new NACCommonErrorCode("1138", "Unable to fetch fim rule by id for profile");
    public static NACCommonErrorCode UNABLE_TO_FETCH_CATEGORIES_FOR_CUSTOMER = new NACCommonErrorCode("1139", "Unable to fetch all categories for customer");
    public static NACCommonErrorCode UNABLE_TO_FETCH_DELETED_CATEGORIES_FOR_CUSTOMER = new NACCommonErrorCode("1140", "Unable to fetch all deleted categories for customer");
    public static NACCommonErrorCode UNABLE_TO_DELETE_MONITORING_PROFILE_CATEGORY = new NACCommonErrorCode("1141", "Unable to delete monitoring profile category");

    public static NACCommonErrorCode CHARACTER_LIMIT_EXCEEDED = new NACCommonErrorCode("1142", "input for {} field cannot be more than {} characters long");
    public static NACCommonErrorCode MANDATORY_FIELD_NOT_PROVIDED = new NACCommonErrorCode("1143", "{} is not provided");
    public static NACCommonErrorCode INPUT_CANNOT_BE_NULL_OR_BLANK = new NACCommonErrorCode("1144", "Input for {} cannot be null or blank");
    public static NACCommonErrorCode FIELD_CANNOT_BE_UPDATED = new NACCommonErrorCode("1145", "{} cannot be updated for existing {}");
    public static NACCommonErrorCode NULL_ID_PASSED_FOR_DELETE_1 = new NACCommonErrorCode("1146", "{} id to be deleted is null for customer id : {}");
    public static NACCommonErrorCode NULL_ID_PASSED_FOR_DELETE_2 = new NACCommonErrorCode("1147", "{} id to be deleted is null for {} with id {} for customer id : {}");
    public static NACCommonErrorCode NULL_ID_PASSED_FOR_UPDATE = new NACCommonErrorCode("1148", "{} id to be updated is null for customer id : {}");
    public static NACCommonErrorCode UNIQUE_NAME_CONFLICT_ERROR = new NACCommonErrorCode("1149", "{} with same name exists for customer id - {}");
    public static NACCommonErrorCode ENTITY_DOES_NOT_EXIST = new NACCommonErrorCode("1150", "{} with Id - {} does not exist for {} id - {}");
    public static NACCommonErrorCode CANNOT_ADD_RULE_TO_IMPORTED_PROFILE = new NACCommonErrorCode("1151", "Rules cannot be added to a profile having sync type : {}");
    public static NACCommonErrorCode CANNOT_DELETE_RULE_FROM_IMPORTED_PROFILE = new NACCommonErrorCode("1152", "Rules cannot be deleted from a profile having sync type : {} for profile id {} for customer id {} ");
    public static NACCommonErrorCode CANNOT_ACTIVATE_PROFILE_WITHOUT_RULES = new NACCommonErrorCode("1153", "profile can not be activated, It does not have any rules associated");
    public static NACCommonErrorCode PROFILE_ALREADY_HAS_SAME_STATUS = new NACCommonErrorCode("1154", "profile status can not updated, It is already having same status");
    public static NACCommonErrorCode ID_NOT_ASSOCIATED_ERROR = new NACCommonErrorCode("1155", "{} with id - {} does not belong to {} with id - {} for customer id : {}");
    public static NACCommonErrorCode INVALID_SYSTEM_PROFILE_OPERATION = new NACCommonErrorCode("1156", "{} cannot be added to system profiles");
    public static NACCommonErrorCode ACTION_NOT_SUPPORTED_FOR_SYSTEM_PROFILE = new NACCommonErrorCode("1157", "{} is not supported for System Monitoring Profile");
    public static NACCommonErrorCode SYSTEM_CATEGORY_CANNOT_BE_UPDATED = new NACCommonErrorCode("1158", "System Category cannot be updated");
    public static NACCommonErrorCode INVALID_PROFILE_ID_TO_IMPORT = new NACCommonErrorCode("1159", "Cannot import System Profile with id - {}, Either it does not exist or is Deactivated");
    public static NACCommonErrorCode INVALID_SYNCTYPE_FOR_IMPORT = new NACCommonErrorCode("1160", "Invalid sync type, valid syncType for import profile can be one of these : UNRESTRICTED, LOCKED_READONLY or LOCKED_SYNC");
    public static NACCommonErrorCode INVALID_FILTER_FORMAT = new NACCommonErrorCode("1161", "Invalid filter, Please provide filter in valid format");
    public static NACCommonErrorCode INVALID_FILTER_ATTRIBUTE_FOR_CATEGORY = new NACCommonErrorCode("1162", "Invalid filter attribute, Valid attributes are name and deleted");
    public static NACCommonErrorCode REFERENCE_EXISTS_ERROR = new NACCommonErrorCode("1163", "{} with customer id - {} and id - {} is used by one or multiple {}");
    public static NACCommonErrorCode DUPLICATE_IDS = new NACCommonErrorCode("1164", "Following Id(s) are already associated with the profile id - {}: {}");
    public static NACCommonErrorCode UPDATE_NOT_ALLOWED  = new NACCommonErrorCode("1165", "Imported profile having sync type {} or {} cannot be updated. Profile id : {}");

    public static NACCommonErrorCode CANNOT_DELETE_RULE_FROM_ACTIVATED_PROFILE_WITH_SINGLE_RULE  = new NACCommonErrorCode("1166", "Rules cannot be deleted from a activated profile associated with single rule");

    public static NACCommonErrorCode UNABLE_TO_CONVERT_TO_JSON = new NACCommonErrorCode("1169", "Unable to convert to json string");
    public static NACCommonErrorCode UNABLE_TO_CONVERT_JSON_STRING_TO_LIST = new NACCommonErrorCode("1170", "Unable to convert to json string");
    public static NACCommonErrorCode UNABLE_TO_FILTER_ATTRIBUTES_FOR_JSON_RESPONSE = new NACCommonErrorCode("1171", "Unable to filter attributes for json response");
    public static NACCommonErrorCode UNABLE_TO_CONVERT_TO_MAP = new NACCommonErrorCode("1172", "Unable to convert to map");
    public static NACCommonErrorCode MONITORING_PROFILE_COULD_NOT_BE_INDEXED = new NACCommonErrorCode("1173","Monitoring profile with id : {} could not be indexed");
    public static NACCommonErrorCode RULE_COULD_NOT_BE_CREATED = new NACCommonErrorCode("1174","Rule with following attributes could not be created  : {} ");
    public static NACCommonErrorCode UNABLE_TO_REPLICATE_RULE_WITH_ID = new NACCommonErrorCode("1175","Unable to replicate rule with id : {} ");
    public static NACCommonErrorCode ERROR_FETCHING_ASSETS_FROM_FIM_ASSETS_API = new NACCommonErrorCode("1176","Error while fetching assets from fim assets api - {}");

    public static NACCommonErrorCode UNABLE_TO_DELETE_RULES_FOR_PROFILE_ID = new NACCommonErrorCode("1181","Unable to delete rules for profile id : {} ");
    public static NACCommonErrorCode UNABLE_TO_PUBLISH_KAFKA_MESSAGE_FOR_PROFILE_UPDATE = new NACCommonErrorCode("1182","Unable to publish kafka message for profile update");
    public static NACCommonErrorCode UNABLE_TO_PUBLISH_KAFKA_MESSAGE = new NACCommonErrorCode("1183","Unable to publish kafka message");
    public static NACCommonErrorCode UNABLE_TO_PUBLISH_KAFKA_MESSAGE_FOR_RULE_DELETE = new NACCommonErrorCode("1184","Unable to publish kafka message for profile rule delete");
    public static NACCommonErrorCode UNABLE_TO_PUBLISH_KAFKA_MESSAGE_FOR_CATEGORY_NAME_UPDATE = new NACCommonErrorCode("1185","Unable to publish kafka message for category update");
    public static NACCommonErrorCode UNABLE_TO_PUBLISH_KAFKA_MESSAGE_FOR_RULE_CHANGE = new NACCommonErrorCode("1183","Unable to publish kafka message for rule add/update");


    //Agent History Service Errors
    public static NACCommonErrorCode UNABLE_TO_CREATE_AGENT_HISTORY = new NACCommonErrorCode(
            "1511", "Unable to create the agent history");
    public static NACCommonErrorCode UNABLE_TO_UPDATE_AGENT_HISTORY = new NACCommonErrorCode(
            "1512", "Unable to update the agent history");
    public static NACCommonErrorCode UNABLE_TO_GET_UNPROCESSED_AGENT_HISTORY_FOR_ACTIVATION = new NACCommonErrorCode(
            "1513", "Unable to get unprocessed agent histories for activation");
    public static NACCommonErrorCode UNABLE_TO_GET_UNPROCESSED_AGENT_HISTORY_FOR_ACTIVATION_FOR_CUSTOMER = new NACCommonErrorCode(
            "1514",
            "Unable to get unprocessed agent histories by activation for manifest scheduler run");


    public static NACCommonErrorCode UNABLE_TO_DELETE_PROFILE_HISTORY = new NACCommonErrorCode(
            "1528", "Unable to delete profile history");
    public static NACCommonErrorCode UNABLE_TO_GET_PROFILE_HISTORIES_TO_PROCESS = new NACCommonErrorCode(
            "1529",
            "Unable to get profile histories to be processed for manifest scheduler run");
    public static NACCommonErrorCode UNABLE_TO_GET_PROFILE_HISTORY_FOR_CUSTOMER = new NACCommonErrorCode(
            "1530", "Unable to get profile history for customer");

    public static NACCommonErrorCode UNABLE_TO_GET_AGENT_HISTORY_FOR_ACTIVATION = new NACCommonErrorCode(
            "1537",
            "Unable to get Agent History Entry which are for activation");

    public static NACCommonErrorCode UNABLE_TO_GET_AGENT_HISTORY_FOR_UNINSTALL = new NACCommonErrorCode(
            "1543",
            "Unable to get Agent History Entry for uninstall which are not processed");

    public static NACCommonErrorCode UNABLE_TO_GET_PROFILES_COUNT = new NACCommonErrorCode("1179", "Unable to get monitoring profiles count");
    public static NACCommonErrorCode UNABLE_TO_GET_PROFILE_IDS_BY_STATUS = new NACCommonErrorCode("1180", "Unable to get monitoring profile ids by status");

    public static NACCommonErrorCode UNABLE_TO_CREATE_MONITORING_PROFILE_DOCUMENT_NOT_INDEXED =
            new NACCommonErrorCode("1181", "Unable to create monitoring profile - document could not be indexed");

    public static NACCommonErrorCode UNABLE_TO_EXPORT_PROFILES = new NACCommonErrorCode("1182", "Unable to export user profiles");
    public static NACCommonErrorCode UNABLE_TO_IMPORT_PROFILES = new NACCommonErrorCode("1183", "Unable to import user profile. Cause : {}");
    public static NACCommonErrorCode UNABLE_TO_PARSE_JSON_FILE = new NACCommonErrorCode("1184", "Unable to parse the json file");
    public static NACCommonErrorCode CATEGORY_DOES_NOT_EXIST = new NACCommonErrorCode("1185", "Category {} doesn't exist");
    public static NACCommonErrorCode UNABLE_TO_TAKE_ACTION_FOR_MONITORING_PROFILE = new NACCommonErrorCode("1186", "Unable to {} monitoring profile");


}