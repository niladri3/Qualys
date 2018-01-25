package com.qualys.nac.serialization;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.qualys.nac.model.PassiveScannerAssetPayload;
import com.qualys.nac.util.SpringContextUtil;
import org.apache.kafka.common.errors.SerializationException;
import org.apache.kafka.common.serialization.Deserializer;

import java.util.Map;

public class PassiveScannerAssetPayloadDeserializer implements Deserializer<PassiveScannerAssetPayload> {

    private ObjectMapper jacksonObjectMapper;

    @Override
    public void configure(Map<String, ?> configs, boolean isKey) {
        jacksonObjectMapper = SpringContextUtil.getObjectMapper();
    }

    @Override
    public PassiveScannerAssetPayload deserialize(String topic, byte[] payloadBytes) {
        try {
            return jacksonObjectMapper.readValue(payloadBytes, PassiveScannerAssetPayload.class);
        } catch (Exception e1) {
            throw new SerializationException(topic);
        }
    }

    @Override
    public void close() {
        // TODO Auto-generated method stub
        
    }

}
