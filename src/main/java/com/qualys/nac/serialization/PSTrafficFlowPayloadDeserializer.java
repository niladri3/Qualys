package com.qualys.nac.serialization;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.qualys.common.logging.service.Logger;
import com.qualys.common.logging.service.LoggingService;
import com.qualys.nac.error.NACCommonErrorCode;
import com.qualys.nac.model.traffic20.PSTrafficFlow;
import com.qualys.nac.util.SpringContextUtil;
import org.apache.kafka.common.serialization.Deserializer;

import java.util.Map;

public class PSTrafficFlowPayloadDeserializer implements Deserializer<PSTrafficFlow>{

    private ObjectMapper jacksonObjectMapper;
    private Logger logger;

    @Override
    public void configure(Map<String, ?> configs, boolean isKey) {
        jacksonObjectMapper = new ObjectMapper();
        LoggingService loggingService = (LoggingService) SpringContextUtil.getBean(LoggingService.class);
        logger = loggingService.getLogger(PSTrafficFlowPayloadDeserializer.class);
    }

    @Override
    public PSTrafficFlow deserialize(String topic, byte[] payloadBytes) {
        try {
            return jacksonObjectMapper.readValue(payloadBytes, PSTrafficFlow.class);
        } catch (Exception e) {
            logger.error(NACCommonErrorCode.UNABLE_TO_DESERIALIZE_MESSAGE, e);
            return null;
        }
    }

    @Override
    public void close() {

    }
}
