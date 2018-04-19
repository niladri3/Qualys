package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AssetStringAttribute {

    private String value;
    private Long count;
    private Long timestamp;

    @Override
    public boolean equals(Object o) {

        if (o == this) return true;
        if (!(o instanceof AssetStringAttribute)) {
            return false;
        }

        AssetStringAttribute assetStringAttribute = (AssetStringAttribute) o;

        return ((assetStringAttribute.value.equals(value) &&
                assetStringAttribute.timestamp.equals(timestamp)));
    }

    @Override
    public int hashCode() {
        return value.hashCode() + timestamp.intValue();
    }
}
