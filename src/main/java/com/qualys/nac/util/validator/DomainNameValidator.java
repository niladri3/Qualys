package com.qualys.nac.util.validator;

import com.qualys.nac.error.NACCommonErrorCode;
import com.qualys.nac.exception.NACIllegalArgumentException;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.validator.routines.DomainValidator;

@NoArgsConstructor
public class DomainNameValidator {
    public static void updateGenericDomains(String[] domains) {
        DomainValidator.updateTLDOverride(DomainValidator.ArrayType.GENERIC_PLUS, domains);
    }

    public static boolean validateDomain(String domainName) {

        if (StringUtils.isEmpty(domainName)) {
            throw new NACIllegalArgumentException(NACCommonErrorCode.INPUT_CANNOT_BE_NULL_OR_BLANK, "domainName");
        }

        return DomainValidator.getInstance().isValid(domainName);
    }
}
