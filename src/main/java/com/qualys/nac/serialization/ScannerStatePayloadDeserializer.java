package com.qualys.nac.serialization;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.qualys.common.logging.service.Logger;
import com.qualys.common.logging.service.LoggingService;
import com.qualys.nac.error.NACCommonErrorCode;
import com.qualys.nac.model.management.StatePayload;
import com.qualys.nac.util.SpringContextUtil;
import org.apache.kafka.common.serialization.Deserializer;

import java.util.Map;

/**
 * Deserializer used in Kafka consumer for de-serializing the {@link StatePayload} from Kafka topic.
 */
public class ScannerStatePayloadDeserializer implements Deserializer<StatePayload> {
    private ObjectMapper objectMapper;
    private Logger logger;

    @Override
    public void configure(Map<String, ?> configs, boolean isKey) {
        objectMapper = SpringContextUtil.getObjectMapper();
        LoggingService loggingService = (LoggingService) SpringContextUtil.getBean(LoggingService.class);
        logger = loggingService.getLogger(ScannerStatePayloadDeserializer.class);
    }

    @Override
    public StatePayload deserialize(String topic, byte[] scannerStatePayloadBytes) {
        try {
            return objectMapper.readValue(scannerStatePayloadBytes, StatePayload.class);
        } catch (Exception ex) {
            logger.error(NACCommonErrorCode.UNABLE_TO_DESERIALIZE_MESSAGE, ex);
            return null;
        }
    }

    @Override
    public void close() {

    }
}
