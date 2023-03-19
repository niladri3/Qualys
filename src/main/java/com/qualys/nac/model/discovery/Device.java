package com.qualys.nac.model.discovery;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Device {
    private String brandName;
    private String modelName;
    private Double score;
    private String type;

    public Device(String brandName, String modelName, Double score, String type) {
        this.brandName = brandName;
        this.modelName = modelName;
        this.score = score;
        this.type = type;
    }

    public Device(String brandName, Double score, String type) {
        this.brandName = brandName;
        this.score = score;
        this.type = type;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) return true;
        if (!(o instanceof Device)) {
            return false;
        }

        Device device = (Device) o;
        if (null != brandName ? !brandName.equalsIgnoreCase(device.brandName) : device.brandName != null) return false;
        return modelName != null ? modelName.equalsIgnoreCase(device.modelName) : device.modelName == null;
    }

    @Override
    public int hashCode() {
        int result = (null != brandName ? brandName.toLowerCase().hashCode() : 0);
        result = 31 * result + (modelName != null ? modelName.toLowerCase().hashCode() : 0);
        return result;
    }
}
