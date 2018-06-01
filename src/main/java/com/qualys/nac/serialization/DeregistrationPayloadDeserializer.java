package com.qualys.nac.serialization;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.qualys.nac.model.management.DeregistrationPayload;
import com.qualys.nac.util.SpringContextUtil;
import org.apache.kafka.common.errors.SerializationException;
import org.apache.kafka.common.serialization.Deserializer;

import java.util.Map;

public class DeregistrationPayloadDeserializer implements Deserializer<DeregistrationPayload> {

    private ObjectMapper objectMapper;

    @Override
    public void configure(Map<String, ?> configs, boolean isKey) {
        objectMapper = SpringContextUtil.getObjectMapper();
    }

    @Override
    public DeregistrationPayload deserialize(String topic, byte[] payloadBytes) {
        try {
            return objectMapper.readValue(payloadBytes, DeregistrationPayload.class);
        } catch (Exception ex) {
            throw new SerializationException(topic, ex);
        }
    }

    @Override
    public void close() {

    }
}
