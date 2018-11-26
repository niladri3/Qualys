package com.qualys.nac.model.discovery;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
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

    @Override
    public boolean equals(Object o) {

        if (o == this) return true;
        if (!(o instanceof Device)) {
            return false;
        }

        Device device = (Device) o;
        if (null != device.brandName && null != device.modelName) {
            return (device.brandName.equalsIgnoreCase(brandName) && device.modelName.equalsIgnoreCase(modelName));
        }

        return false;
    }

    @Override
    public int hashCode() {
        if (null != brandName & null != modelName)
            return brandName.toLowerCase().hashCode() + modelName.toLowerCase().hashCode();
        else
            return 0;
    }
}
