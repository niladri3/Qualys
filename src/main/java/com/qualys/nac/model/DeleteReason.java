package com.qualys.nac.model;

/**
 * @author prokade
 */
public enum DeleteReason {
    LINK,
    IP_MOVEMENT,
    IPF_PURGE,
    CLEANUP_TRIGGER,
    PURGE,
    NON_HOST_DETECTED,
    USER_DELETE,
    MERGED_ASSET,
    MANAGED_ASSET_DELETE,
    RULE_BASED_DELETE,
    HARD_DELETE
}
