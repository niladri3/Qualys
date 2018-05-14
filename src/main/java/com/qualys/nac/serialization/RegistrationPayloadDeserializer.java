package com.qualys.nac.serialization;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.qualys.nac.model.management.RegistrationPayload;
import com.qualys.nac.util.SpringContextUtil;
import org.apache.kafka.common.errors.SerializationException;
import org.apache.kafka.common.serialization.Deserializer;

import java.util.Map;

public class RegistrationPayloadDeserializer implements Deserializer<RegistrationPayload> {

    private ObjectMapper jacksonObjectMapper;

    @Override
    public void configure(Map<String, ?> configs, boolean isKey) {
        jacksonObjectMapper = SpringContextUtil.getObjectMapper();
    }

    @Override
    public RegistrationPayload deserialize(String topic, byte[] payloadBytes) {
        try {
            return jacksonObjectMapper.readValue(payloadBytes, RegistrationPayload.class);
        } catch (Exception ex) {
            throw new SerializationException(topic, ex);
        }
    }

    @Override
    public void close() {
    }
}
