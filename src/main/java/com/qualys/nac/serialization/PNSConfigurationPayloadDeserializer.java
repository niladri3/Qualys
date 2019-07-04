package com.qualys.nac.serialization;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.qualys.common.logging.service.Logger;
import com.qualys.common.logging.service.LoggingService;
import com.qualys.nac.error.NACCommonErrorCode;
import com.qualys.nac.model.management.RegistrationPayload;
import com.qualys.nac.model.pnsconfiguration.PNSConfigurationPayload;
import com.qualys.nac.util.SpringContextUtil;
import org.apache.kafka.common.serialization.Deserializer;

import java.util.Map;

public class PNSConfigurationPayloadDeserializer implements Deserializer<PNSConfigurationPayload> {
    private ObjectMapper jacksonObjectMapper;
    private Logger logger;

    @Override
    public void configure(Map<String, ?> configs, boolean isKey) {
        jacksonObjectMapper = new ObjectMapper();
        LoggingService loggingService = (LoggingService) SpringContextUtil.getBean(LoggingService.class);
        logger = loggingService.getLogger(RegistrationPayloadDeserializer.class);
    }

    @Override
    public PNSConfigurationPayload deserialize(String topic, byte[] payloadBytes) {
        try {
            return jacksonObjectMapper.readValue(payloadBytes, PNSConfigurationPayload.class);
        } catch (Exception ex) {
            logger.error(NACCommonErrorCode.UNABLE_TO_DESERIALIZE_MESSAGE, ex);
            return null;
        }
    }

    @Override
    public void close() {
    }
}
