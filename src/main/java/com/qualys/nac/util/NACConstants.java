package com.qualys.nac.util;

public class NACConstants {

    //Logging Constants
    public static final String CUSTOMER_UUID = "customerUuid";
    public static final String LE_ID = "leId";
    public static final String SENSOR_ID = "sensorId";
    public static final String LE_ASSET_ID = "leAssetId";
    public static final String ASSET_UUID = "assetUuid";
    public static final String CAPS_ASSET_ID = "capsAssetId";
    public static final String TIMESTAMP = "timestamp";
    public static final String NETWORK_ID = "id";
    public static final String NETWORK_NAME = "name";
    public static final String NETWORK_UUID = "networkUuid";

    //Kafka configuration constants
    public static String NUM_OF_RETRIES = "num.of.tries";

    // Redis KEY Seperator
    public static final String CACHE_KEY_SEPERATOR = ":";
    public static final String API_VERSION1_HEADER_VALUE = "application/vnd.qualys.nac.api-v1+json";

    // User Agent Parser Service constants
    public static final String PARSER_RESPONSE_SEPARATOR = " ";
    public static final String DEFAULT_OS_FAMILY = "Other";
    public static final String DEFAULT_DEVICE_NAME = "Other";
    public static final Double DEFAULT_FINAL_OPERATING_SYSTEM_SCORE = 99D;
    public static final Double DEFAULT_FINAL_DEVICE_SCORE = 99D;

    public static final String CLIENTID_SERVERID_SEPARATOR = "#";

    // Asset address to skip
    public static final String EXTERNAL_ASSET_IP_ADDRESS = "0.0.0.0";

    public static final String EXTERNAL_ASSET_IP_ADDRESS_FOR_8_OCTETS = "0000:0000:0000:0000:0000:0000:0000:0000";

    //kafkatopic
    public static String NAC_PASSIVE_SCANNER_JOB_ACK_TOPIC_NAME = "nac-passive-scanner-job-ack-topic-producer";

    public final static String NAC_FILE_METADATA_TOPIC_NAME = "nac-file-metadata-topic-producer";

    public final static String NAC_TECHSUPPORT_TOPIC_NAME = "nac-techsupport-topic-producer";

    public static String KAFKA_RETRY_MESSAGE = "Retrying kafka message : {} on topic : {} with key : {}. Retry count : {}";

    public static final String GENERIC_DEVICE = "generic";

    public static final String LABEL = "label";

    /**
     * OT Protocol Constants starts here
     */
    public static final String OT_PROTOCOL = "OT Protocol";
    public static final String OT_PROTOCOL_NAME_SEPARATOR = ",";
    public static final String SPACE_SEPARATOR = " ";
    public static final String PROTOCOL_COLON_SEPARATOR = ": ";
    public static final String FIRMWARE_VERSION_AND_PATCH_SEPARATOR = ":";
    public static final String BACNET = "BACnet";
    public static final String S7 = "S7";
    public static final String S7PLUS = "S7 Comm Plus";
    public static final String ETHERNET_IP = "Ethernet IP";
    public static final String CIP = "CIP";
    public static final String PROFINET = "Profinet";
    public static final String PROFINET_DCE_RPC = "Profinet DCE-RPC";
    public static final String MODBUS = "modbus";
    public static final String DNP3 = "Dnp3";
    public static final String MQTT = "MQTT";
    public static final String IEC104 = "IEC 104";
    public static final String MMS = "MMS";
    public static final String AMS = "ams";
    public static final String FOX = "Fox";
    public static final String PCCC = "PCCC";
    public static final String FINS = "Fins";
    public static final String SLMP = "SLMP";
    public static final String ETHERCAT = "EtherCAT";
    public static final String CC_LINK_IE = "CC-Link IE";
    public static final String MELSOFT = "Melsoft";
    public static final String DELTAV = "DeltaV";
    public static final String CRIMSON = "Crimson";
    public static final String CDP = "CDP";
    public static final String TOYOPUC = "Toyopuc";
    public static final String MICROSOFT_DISCOVERY_PROTOCOL = "Microsoft Discovery Protocol";
    public static final String METASYS_PRIVATE_MESSAGE = "Metasys Private Message";
    public static final String PROCONOS = "Proconos";
    public static final String HONEYWELL_CEENTCOMM = "Honeywell Ceentcomm";
    public static final String SRTP = "SRTP";
    public static final String OPTO = "Opto";
    public static final String PCWORX = "Pcworx";
    /**
     * OT Protocol Constants ends here
     */

    public static final String ADD = "add";
    public static final String REMOVE = "remove";

    public static final String IS_DELETED = "isDeleted";
    public static final String RESET_CACHE_TIMESTAMP = "resetCacheTimestamp";

    public static final String CUSTOMER_BASELINE_COMPLETED = "baselineCompleted";
    public static final String CUSTOMER_BASELINE_START_TIME = "startTimestamp";
    public static final String CUSTOMER_BASELINE_END_TIME = "completionTimestamp";
    public static final String CUSTOMER_BASELINE_FAILED_CUSTOMER = "failedCustomer";

    //Ceph Bucket
    public static final String PASSIVE_SENSOR_FEEDBACK = "passive-sensor-feedback";
    public static final String PASSIVE_SENSOR_TECHSUPPORT = "passive-sensor-techsupport";

    /**
     * IP Address subnet limits
     */
    public static final int LEAST_VALID_IPv4_CIDR = 1;
    public static final int LEAST_VALID_IPv6_CIDR = 1;
    public static final int MAX_VALID_IPv4_CIDR = 32;
    public static final int MAX_VALID_IPv6_CIDR = 128;
    public static final int LEAST_ALLOWED_IPv4_CIDR = 8;
    public static final int MAX_ALLOWED_IPv4_CIDR = 32;
    public static final String IPV4 = "ipv4";
    public static final String IPV6 = "ipv6";

    public static final String DYNAMIC_TAG_ENGINE_NETWORK_RANGE = "NETWORK_RANGE";
    public static final String DYNAMIC_TAG_ENGINE_NETWORK_RANGE_ENHANCED = "NETWORK_RANGE_ENHANCED";

    public static final String NETWORKS = "NETWORKS";
    public static final String IPDETAILS = "IP_DETAILS";
    public static final String COLON = ":";
    public static final String ASSET_MAP_KEY_SEPARATOR = "#";

    //Kafka EnforceSecurityProtocol property
    public static final String AUTO = "AUTO";

    public static final String DOT_LOCAL = ".local";
    public static final String DOT = ".";

    public static final String VENDOR_NAME = "vendorName";
    public static final String SERIAL_NUMBER = "serialNumber";
    public static final String FIRMWARE_VERSION = "firmwareVersion";
    public static final String FIRMWARE = "firmware";
    public static final String BOOT_VERSION = "bootVersion";
    public static final String VENDOR_ID = "vendorId";
    public static final String ORDER_ID = "orderId";
    public static final String MODULE_TYPE = "moduleType";
    public static final String EQUIPMENT_VENDOR = "equipmentVendor";
    public static final String EQUIPMENT_TYPE = "equipmentType";
    public static final String DEVICE_TYPE = "deviceType";
    public static final String APPLICATION_VERSION = "applicationVersion";
    public static final String MODEL_NAME = "modelName";
    public static final String SOFTWARE_VERSION = "softwareVersion";
    public static final String CAPABILITIES = "capabilities";

    public static final String PART_NUMBER = "partNumber";
    public static final String PRODUCT_NAME = "productName";
    public static final String ITEM_REVISION = "itemRevision";
    public static final String XML_DATA = "xmlData";
    public static final String ORDER_IDs = "orderIds";
    public static final String BRAND_NAME = "brandName";

    public static final String PRODUCT_CODE = "productCode";
    public static final String OS_NAME = "osName";
    public static final String OS_VERSION = "osVersion";
    public static final String SYSTEM_DESCRIPTION = "systemDescription";
    public static final String REVISION = "revision";

    public static final String CPU_INFO = "cpuInfo";
    public static final String MODEL_NUMBER = "modelNumber";
    public static final String APP_VERSION = "appVersion";
    public static final String OEM_NAME = "oemName";
    public static final String MODULE_NAME = "moduleName";

    public static final String S7_Order_ID_PREFIX = "6ES7";

    public static final String PLATFORM = "platform";
    public static final String RELATIONSHIP = "relationship";
    public static final String UNIT_ADDRESS = "unitAddress";
    public static final String SLAVE_ADDRESS = "slaveAddress";
    public static final String REVISION_NO = "revisionNo";
    public static final String SERIAL_NO = "serialNo";

    public static final String FIRMWARE_PATCH = "firmwarePatch";
    public static final String BOOT_PATCH = "bootPatch";
    public static final String UNIQUE_IDENTIFIER = "uniqueIdentifier";
    public static final String SLOT_NO = "slotNo";
    public static final String TYPE = "type";

    /**
     * API Constants
     */
    public static final String CONTENT_TYPE = "Content-Type";
    public static final String PATH_PARAM_PREFIX_CURLY_BRACE = "{";
    public static final String PATH_PARAM_SUFFIX_CURLY_BRACE = "}";

    /**
     * Other Application constants
     */
    public static final boolean DEFAULT_CUSTOMER_CONSENT_FOR_ASSET_DATA_COLLECTION = false;

    public static final String CAPS_EXCLUDE_CONFIG_REDIS_CHANNEL = "caps-exclude-config-channel";

    public static final String CDR_DEPLOYMENT_TABLE = "cdr_deployment";
    public static final String CDR_SENSOR_TABLE = "cdr_sensor";

    public static final String SCHEDULE_BATCH_ASSET_DELETE_TRIGGER_GROUP = "schedule-batch-asset-delete";

}
