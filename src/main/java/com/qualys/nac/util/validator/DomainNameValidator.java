package com.qualys.nac.util.validator;

import com.qualys.nac.error.NACCommonErrorCode;
import com.qualys.nac.exception.NACIllegalArgumentException;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.validator.routines.DomainValidator;

import java.util.regex.Pattern;

public class DomainNameValidator {

    private static Pattern compiledPattern = null;

    public static void compile(String regex) {
        if (StringUtils.isEmpty(regex))
            return;
        compiledPattern = Pattern.compile(regex);
    }

    public static boolean validateDomain(String domainName) {

        if (StringUtils.isEmpty(domainName)) {
            throw new NACIllegalArgumentException(NACCommonErrorCode.INPUT_CANNOT_BE_NULL_OR_BLANK, "domainName");
        }

        return DomainValidator.getInstance().isValid(domainName);
    }

    public static boolean validateDomainWithRegex(String domainName) {

        if (StringUtils.isEmpty(domainName)) {
            throw new NACIllegalArgumentException(NACCommonErrorCode.INPUT_CANNOT_BE_NULL_OR_BLANK, "domainName");
        }

        return null != compiledPattern && compiledPattern.matcher(domainName.toLowerCase()).matches();
    }
}
