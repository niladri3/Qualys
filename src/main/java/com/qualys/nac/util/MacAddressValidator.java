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
}
