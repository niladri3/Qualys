package com.qualys.nac.model.discovery;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;
import lombok.Data;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AssetAttribute {
    private Long count;
    private Long timestamp;

    @Override
    public boolean equals(Object o) {

        if (o == this) return true;
        if (!(o instanceof AssetAttribute)) {
            return false;
        }

        AssetAttribute assetAttribute = (AssetAttribute) o;

        return ((assetAttribute.count.equals(count) &&
                assetAttribute.timestamp.equals(timestamp)));
    }

    @Override
    public int hashCode() {
        return count.intValue() + timestamp.intValue();
    }
}
