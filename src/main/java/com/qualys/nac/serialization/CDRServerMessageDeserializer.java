package com.qualys.nac.serialization;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.qualys.common.logging.service.Logger;
import com.qualys.common.logging.service.LoggingService;
import com.qualys.nac.error.NACCommonErrorCode;
import com.qualys.nac.model.cdr.CDRDeploymentServerMessage;
import com.qualys.nac.util.SpringContextUtil;
import org.apache.kafka.common.serialization.Deserializer;

import java.util.Map;

public class CDRServerMessageDeserializer implements Deserializer<CDRDeploymentServerMessage> {

    private ObjectMapper objectMapper;
    private Logger logger;


    @Override
    public void configure(Map<String, ?> configs, boolean isKey) {
        objectMapper = new ObjectMapper();
        LoggingService loggingService = (LoggingService) SpringContextUtil.getBean(LoggingService.class);
        logger = loggingService.getLogger(CDRServerMessageDeserializer.class);
    }

    @Override
    public CDRDeploymentServerMessage deserialize(String s, byte[] bytes) {
        try {
            return objectMapper.readValue(bytes, CDRDeploymentServerMessage.class);
        } catch (Exception ex) {
            logger.error(NACCommonErrorCode.UNABLE_TO_DESERIALIZE_MESSAGE, ex);
            return null;
        }
    }

    @Override
    public void close() {
        Deserializer.super.close();
    }
}
