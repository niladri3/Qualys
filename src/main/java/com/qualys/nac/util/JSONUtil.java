package com.qualys.nac.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.qualys.common.logging.service.Logger;
import com.qualys.common.logging.service.LoggingService;
import com.qualys.nac.error.NACCommonErrorCode;

public class JSONUtil {
    private static ObjectMapper objectMapper;
    private static Logger logger;

    static {
        objectMapper = SpringContextUtil.getObjectMapper();
        LoggingService loggingService = (LoggingService) SpringContextUtil.getBean(LoggingService.class);
        logger = loggingService.getLogger(JSONUtil.class);
    }

    public static String convertToJson(Object object) {
        try {
            return objectMapper.writeValueAsString(object);
        } catch (Exception e) {
            logger.error(NACCommonErrorCode.UNABLE_TO_CONVERT_TO_JSON, e);
            return null;
        }
    }
}
