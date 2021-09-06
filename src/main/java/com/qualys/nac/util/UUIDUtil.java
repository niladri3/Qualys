package com.qualys.nac.util;

import java.util.UUID;

/**
 * @author prokade
 */
public class UUIDUtil {
    /**
     * generate name based UUID based on inputStr
     *
     * @param inputStr
     * @return
     */
    public static String generateNameBasedUUID(String inputStr) {
        return UUID.nameUUIDFromBytes(inputStr.getBytes()).toString();
    }
}
