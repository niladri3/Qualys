package com.qualys.nac.serialization;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.qualys.nac.model.management.PassiveScannerRegistrationPayload;
import com.qualys.nac.util.SpringContextUtil;
import org.apache.kafka.common.errors.SerializationException;
import org.apache.kafka.common.serialization.Deserializer;

import java.util.Map;

public class PassiveScannerRegistrationPayloadDeserializer implements Deserializer<PassiveScannerRegistrationPayload> {

    private ObjectMapper jacksonObjectMapper;

    @Override
    public void configure(Map<String, ?> configs, boolean isKey) {
        jacksonObjectMapper = SpringContextUtil.getObjectMapper();
    }

    @Override
    public PassiveScannerRegistrationPayload deserialize(String topic, byte[] payloadBytes) {
        try {
            return jacksonObjectMapper.readValue(payloadBytes, PassiveScannerRegistrationPayload.class);
        } catch (Exception ex) {
            throw new SerializationException(topic, ex);
        }
    }

    @Override
    public void close() {
    }
}
