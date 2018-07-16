package com.qualys.nac.serialization;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.qualys.common.logging.service.Logger;
import com.qualys.common.logging.service.LoggingService;
import com.qualys.nac.error.NACCommonErrorCode;
import com.qualys.nac.model.management.ScannerStatePayload;
import com.qualys.nac.util.SpringContextUtil;
import org.apache.kafka.common.serialization.Deserializer;

import java.util.Map;

/**
 * Deserializer used in Kafka consumer for de-serializing the {@link ScannerStatePayload} from Kafka topic.
 */
public class ScannerStatePayloadDeserializer implements Deserializer<ScannerStatePayload> {
    private ObjectMapper objectMapper;
    private Logger logger;

    @Override
    public void configure(Map<String, ?> configs, boolean isKey) {
        objectMapper = SpringContextUtil.getObjectMapper();
        LoggingService loggingService = (LoggingService) SpringContextUtil.getBean(LoggingService.class);
    }

    @Override
    public ScannerStatePayload deserialize(String topic, byte[] scannerStatePayloadBytes) {
        try {
            return objectMapper.readValue(scannerStatePayloadBytes, ScannerStatePayload.class);
        } catch (Exception ex) {
            logger.error(NACCommonErrorCode.UNABLE_TO_DESERIALIZE_MESSAGE, ex);
            return null;
        }
    }

    @Override
    public void close() {

    }
}
