package com.qualys.nac.util;

import com.qualys.nac.error.NACCommonErrorCode;
import com.qualys.nac.exception.NACIllegalArgumentException;
import org.apache.commons.lang3.StringUtils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MacAddressValidator {

    private static Pattern p = Pattern.compile("^([0-9A-Fa-f]{2}[:-]){5}([0-9A-Fa-f]{2})$");

    public static boolean validateMacAddress(String macAddress) {

        if (StringUtils.isEmpty(macAddress)) {
            throw new NACIllegalArgumentException(NACCommonErrorCode.INPUT_CANNOT_BE_NULL_OR_BLANK, "macAddress");
        }
        Matcher m = p.matcher(macAddress);
        return m.find();
    }

    /**
     * returns true if given MAC is randomized
     * when second char is 2/6/A/E
     *
     * @param macAddress
     * @return
     */
    public static boolean isRandomizedMAC(String macAddress) {
        if (StringUtils.isEmpty(macAddress)) {
            throw new NACIllegalArgumentException(NACCommonErrorCode.INPUT_CANNOT_BE_NULL_OR_BLANK, "macAddress");
        }

        char second = macAddress.toUpperCase().charAt(1);

        return '2' == second || '6' == (second) || 'A' == second || 'E' == second;
    }

    /**
     * if least significant bit of most significant byte is 1 then its multicast mac
     *
     * @param macAddress
     * @return
     */
    public static boolean isMulticastMAC(String macAddress) {
        if (StringUtils.isEmpty(macAddress)) {
            throw new NACIllegalArgumentException(NACCommonErrorCode.INPUT_CANNOT_BE_NULL_OR_BLANK, "macAddress");
        }

        // Remove any delimiters from the input string
        macAddress = macAddress.replaceAll("[^a-fA-F0-9]", "");

        // Convert the first byte of the MAC address to an integer
        int firstByte = Integer.parseInt(macAddress.substring(0, 2), 16);

        // Check if the least significant bit of the first byte is set
        return (firstByte & 1) != 0;
    }
}
