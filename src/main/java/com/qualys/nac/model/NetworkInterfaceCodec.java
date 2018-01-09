package com.qualys.nac.model;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.qualys.nac.util.SpringContextUtil;
import info.archinnov.achilles.exception.AchillesTranscodingException;
import info.archinnov.achilles.type.codec.Codec;

import java.io.IOException;

public class NetworkInterfaceCodec implements Codec<NetworkInterface, String> {

    @Override
    public Class<NetworkInterface> sourceType() {
        return NetworkInterface.class;
    }

    @Override
    public Class<String> targetType() {
        return String.class;
    }

    @Override
    public String encode(NetworkInterface networkInterface) throws AchillesTranscodingException {

        try {
            return SpringContextUtil.getObjectMapper().writeValueAsString(networkInterface);
        } catch (JsonProcessingException jpeException) {
            throw new AchillesTranscodingException(jpeException);
        }
    }

    @Override
    public NetworkInterface decode(String networkInterface) throws AchillesTranscodingException {
        try {
            return SpringContextUtil.getObjectMapper().readValue(networkInterface, NetworkInterface.class);
        } catch(IOException ioException) {
            throw new AchillesTranscodingException(ioException);
        }
    }
}
