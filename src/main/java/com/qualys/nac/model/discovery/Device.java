package com.qualys.nac.model.discovery;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Device {
    private String name;
    private Double score;

    @Override
    public boolean equals(Object o) {

        if (o == this) return true;
        if (!(o instanceof Device)) {
            return false;
        }

        Device device = (Device) o;
        return (device.name.equals(name));
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}
