package com.qualys.nac.serialization;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.qualys.common.logging.service.Logger;
import com.qualys.common.logging.service.LoggingService;
import com.qualys.nac.error.NACCommonErrorCode;
import com.qualys.nac.model.fileparsed.FileParsedAssets;
import com.qualys.nac.util.SpringContextUtil;
import org.apache.kafka.common.serialization.Deserializer;

import java.util.Map;

public class FileParsedAssetDeserializer implements Deserializer<FileParsedAssets> {
    private ObjectMapper objectMapper;
    private Logger logger;

    @Override
    public void configure(Map<String, ?> configs, boolean isKey) {
        objectMapper = SpringContextUtil.getObjectMapper();
        LoggingService loggingService = (LoggingService) SpringContextUtil.getBean(LoggingService.class);
        logger = loggingService.getLogger(this.getClass());
    }

    @Override
    public FileParsedAssets deserialize(String topic, byte[] payloadBytes) {
        try {
            return objectMapper.readValue(payloadBytes, FileParsedAssets.class);
        } catch (Exception e) {
            logger.error(NACCommonErrorCode.UNABLE_TO_DESERIALIZE_MESSAGE, e);
            return null;
        }
    }

    @Override
    public void close() {

    }
}
