package com.qualys.nac.util.parser;

import com.qualys.nac.model.parser.OS;
import com.qualys.nac.util.NACConstants;
import org.apache.commons.lang3.StringUtils;

public class OSUtil {

    /**
     * Validates the values from the instance of {@link OS} and creates the formatted string of Operating System.
     *
     * @param os Instance of {@link OS}.
     * @return Formatted string containing the Operating System family, major, minor, patch and patch minor.
     */
    public static String formOperatingSystemName(OS os) {
        if (null == os) {
            return null;
        }

        String osFamily = os.getFamily();
        if (null == osFamily || osFamily.trim().isEmpty() || osFamily.equalsIgnoreCase(NACConstants.DEFAULT_OS_FAMILY)) {
            return null;
        }

        StringBuilder operatingSystem = new StringBuilder();
        operatingSystem.append(os.getFamily());

        if (StringUtils.isNotEmpty(os.getMajor())) {
            operatingSystem.append(NACConstants.PARSER_RESPONSE_SEPARATOR).append(os.getMajor());
        }
        if (StringUtils.isNotEmpty(os.getMinor())) {
            operatingSystem.append(NACConstants.PARSER_RESPONSE_SEPARATOR).append(os.getMinor());
        }
        if (StringUtils.isNotEmpty(os.getPatch())) {
            operatingSystem.append(NACConstants.PARSER_RESPONSE_SEPARATOR).append(os.getPatch());
        }
        if (StringUtils.isNotEmpty(os.getPatchMinor())) {
            operatingSystem.append(NACConstants.PARSER_RESPONSE_SEPARATOR).append(os.getPatchMinor());
        }
        return operatingSystem.toString();
    }
}
