package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AssetStringAttribute {

    private String value;
    private Long count;
    private Double timestamp;

    @Override
    public boolean equals(Object o) {

        if (o == this) return true;
        if (!(o instanceof AssetStringAttribute)) {
            return false;
        }

        AssetStringAttribute assetStringAttribute = (AssetStringAttribute) o;

        return assetStringAttribute.value.equals(value);
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }
}
