package com.qualys.nac.serialization;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.qualys.nac.model.kafka.AssetDiscoveryListPayload;
import com.qualys.nac.util.SpringContextUtil;
import org.apache.kafka.common.errors.SerializationException;
import org.apache.kafka.common.serialization.Deserializer;
import java.util.Map;

public class AssetDiscoveryListPayloadDeserializer implements Deserializer<AssetDiscoveryListPayload> {

    private ObjectMapper jacksonObjectMapper;

    @Override
    public void configure(Map<String, ?> configs, boolean isKey) {
        jacksonObjectMapper = SpringContextUtil.getObjectMapper();
    }

    @Override
    public AssetDiscoveryListPayload deserialize(String topic, byte[] payloadBytes) {
        try {
            return jacksonObjectMapper.readValue(payloadBytes, AssetDiscoveryListPayload.class);
        } catch (Exception e1) {
            throw new SerializationException(topic);
        }
    }

    @Override
    public void close() {
        // TODO Auto-generated method stub
        
    }

}
