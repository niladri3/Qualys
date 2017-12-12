package com.qualys.nac.serialization;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.qualys.nac.model.AssetDiscoveryListPayload;
import com.qualys.nac.model.LECommunication;
import com.qualys.nac.util.SpringContextUtil;
import org.apache.kafka.common.errors.SerializationException;
import org.apache.kafka.common.serialization.Deserializer;

import java.util.Map;

public class LECommunicationDeserializer implements Deserializer<LECommunication> {

    private ObjectMapper jacksonObjectMapper;

    @Override
    public void configure(Map<String, ?> configs, boolean isKey) {
        jacksonObjectMapper = SpringContextUtil.getObjectMapper();
    }

    @Override
    public LECommunication deserialize(String topic, byte[] payloadBytes) {
        try {
            return jacksonObjectMapper.readValue(payloadBytes, LECommunication.class);
        } catch (Exception e1) {
            throw new SerializationException(topic);
        }
    }

    @Override
    public void close() {
        // TODO Auto-generated method stub
        
    }

}
