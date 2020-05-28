package com.qualys.nac.model.uapraser;

import com.qualys.nac.model.discovery.AssetAttribute;
import com.qualys.nac.util.JSONUtil;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * Used as an input for "nac-ua-parser-service" for parsing the given HTTP User agent strings.
 */
    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public class UserAgentAttribute {

        private String leId;
        private String leAssetId;
        private String macAddress;
        private String hostname;
        private String address;
        private Map<String, AssetAttribute> httpUserAgents;
        private Map<String, AssetAttribute> httpServerAgents;
        private Long timestamp;

        @Override
        public String toString() {
            return JSONUtil.convertToJson(this);
        }
    }
