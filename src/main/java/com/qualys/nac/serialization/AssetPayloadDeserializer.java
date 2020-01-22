package com.qualys.nac.serialization;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.qualys.common.logging.service.Logger;
import com.qualys.common.logging.service.LoggingService;
import com.qualys.nac.error.NACCommonErrorCode;
import com.qualys.nac.model.asset.AssetPayload;
import com.qualys.nac.util.SpringContextUtil;
import org.apache.kafka.common.serialization.Deserializer;

import java.io.IOException;
import java.util.Map;

/**
 * Deserializer for {@link AssetPayload}. </p>
 * If deserialization of Kafka message to {@link AssetPayload} is failed then null value is returned in order to avoid
 * the exception at {@link com.qualys.libraries.mom.kafka.consumer.TopicProcessor}
 * and {@link com.qualys.libraries.mom.kafka.consumer.BatchTopicProcessor}, which would stop the processor thread.
 */
public class AssetPayloadDeserializer implements Deserializer<AssetPayload> {
    private ObjectMapper objectMapper;
    private Logger logger;

    @Override
    public void configure(Map<String, ?> configs, boolean isKey) {
        objectMapper = new ObjectMapper();
        LoggingService loggingService = (LoggingService) SpringContextUtil.getBean(LoggingService.class);
        logger = loggingService.getLogger(AssetPayloadDeserializer.class);
    }

    @Override
    public AssetPayload deserialize(String topic, byte[] data) {
        try {
            return objectMapper.readValue(data, AssetPayload.class);
        } catch (IOException e) {
            logger.error(NACCommonErrorCode.UNABLE_TO_DESERIALIZE_MESSAGE, e);
        }
        return null;
    }

    @Override
    public void close() {
    }
}
