package com.qualys.nac.serialization;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.qualys.nac.model.Command.CommandPayload;
import com.qualys.nac.util.SpringContextUtil;
import org.apache.kafka.common.errors.SerializationException;
import org.apache.kafka.common.serialization.Deserializer;
import org.apache.kafka.common.serialization.Serializer;

import java.util.Map;

public class CommandPayloadDeserializer implements Deserializer<CommandPayload> {

    private ObjectMapper jacksonObjectMapper;

    @Override
    public void configure(Map<String, ?> configs, boolean isKey) {
        jacksonObjectMapper = SpringContextUtil.getObjectMapper();
    }

    @Override
    public CommandPayload deserialize(String topic, byte[] payloadBytes) {
        try {
            return jacksonObjectMapper.readValue(payloadBytes, CommandPayload.class);
        } catch (Exception ex) {
            throw new SerializationException(topic, ex);
        }
    }

    @Override
    public void close() {

    }
}
