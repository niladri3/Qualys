package com.qualys.nac.util.validator;


import com.qualys.nac.error.NACCommonErrorCode;
import com.qualys.nac.exception.NACIllegalArgumentException;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DuplicateValueValidator {

    public static void validate(List<String> list) {

        Set<String> store = new HashSet<>();
        for (String data : list) {
            if (!store.add(data)) {
                throw new NACIllegalArgumentException(NACCommonErrorCode.DUPLICATE_DATA, data);
            }
        }
    }
}
