package com.qualys.nac.util.validator;

import com.qualys.nac.error.NACCommonErrorCode;
import com.qualys.nac.exception.NACIllegalArgumentException;
import org.apache.commons.lang3.StringUtils;

public class DomainNameValidator {
    public static boolean validateDomain(String domainName) {

        if (StringUtils.isEmpty(domainName)) {
            throw new NACIllegalArgumentException(NACCommonErrorCode.INPUT_CANNOT_BE_NULL_OR_BLANK, "domainName");
        }

        if (!org.apache.commons.validator.routines.DomainValidator.getInstance().isValid(domainName)) {
            return false;
        }
        return true;
    }
}
