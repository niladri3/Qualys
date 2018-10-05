package com.qualys.nac.model.asset;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.qualys.nac.util.SpringContextUtil;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AssetPayload implements Serializable     {
    private String customerUuid;
    private String leId;
    private List<Asset> assets;


    @Override
    public String toString() {
        try {
            return SpringContextUtil.getObjectMapper().writeValueAsString(this);
        } catch (JsonProcessingException jpe) {
            return null;
        }
    }
}
