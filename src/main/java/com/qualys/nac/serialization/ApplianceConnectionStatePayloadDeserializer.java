package com.qualys.nac.serialization;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.qualys.common.logging.service.Logger;
import com.qualys.common.logging.service.LoggingService;
import com.qualys.nac.error.NACCommonErrorCode;
import com.qualys.nac.model.websocket.ApplianceConnectionStatePayload;
import com.qualys.nac.util.SpringContextUtil;
import org.apache.kafka.common.serialization.Deserializer;

import java.util.Map;

public class ApplianceConnectionStatePayloadDeserializer implements Deserializer<ApplianceConnectionStatePayload> {

    private ObjectMapper objectMapper;
    private Logger logger;

    @Override
    public void configure(Map<String, ?> configs, boolean isKey) {
        objectMapper = SpringContextUtil.getObjectMapper();
        LoggingService loggingService = (LoggingService) SpringContextUtil.getBean(LoggingService.class);
        logger = loggingService.getLogger(ApplianceConnectionStatePayloadDeserializer.class);
    }

    @Override
    public ApplianceConnectionStatePayload deserialize(String topic, byte[] data) {
        try{
            return objectMapper.readValue(data, ApplianceConnectionStatePayload.class);
        } catch (Exception ex) {
            logger.error(NACCommonErrorCode.UNABLE_TO_DESERIALIZE_MESSAGE, ex);
            return null;
        }
    }

    @Override
    public void close() {

    }
}
