package com.qualys.nac.serialization;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.qualys.common.logging.service.Logger;
import com.qualys.common.logging.service.LoggingService;
import com.qualys.nac.error.NACCommonErrorCode;
import com.qualys.nac.model.configuration.NPSCloudConfigPayload;
import com.qualys.nac.util.SpringContextUtil;
import org.apache.kafka.common.serialization.Deserializer;

import java.util.Map;

public class NPSCloudConfigPayloadDeserializer implements Deserializer<NPSCloudConfigPayload> {

    private ObjectMapper jacksonObjectMapper;
    private Logger logger;

    @Override
    public void configure(Map<String, ?> configs, boolean isKey) {
        jacksonObjectMapper = SpringContextUtil.getObjectMapper();
        LoggingService loggingService = (LoggingService) SpringContextUtil.getBean(LoggingService.class);
        logger = loggingService.getLogger(this.getClass());
    }

    @Override
    public NPSCloudConfigPayload deserialize(String topic, byte[] data) {
        try {
            return jacksonObjectMapper.readValue(data, NPSCloudConfigPayload.class);
        } catch (Exception e) {
            logger.error(NACCommonErrorCode.UNABLE_TO_DESERIALIZE_MESSAGE, e);
            return null;
        }
    }

    @Override
    public void close() {

    }
}
