package com.qualys.nac.model.parser;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.*;

import java.util.Map;
import java.util.Objects;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Device {
    @JsonIgnore
    private static final ObjectMapper objectMapper = new ObjectMapper();
    @Getter
    @Setter
    private String deviceName;

    @Getter
    @Setter
    private String brandName;

    @Getter
    @Setter
    private String modelName;

    @Override
    public String toString() {
        String json = "";
        try {
            json = objectMapper.writeValueAsString(this);
        } catch (Exception e) {

        }
        return json;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Device device = (Device) o;
        return Objects.equals(deviceName, device.deviceName) &&
                Objects.equals(brandName, device.brandName) &&
                Objects.equals(modelName, device.modelName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(deviceName, brandName, modelName);
    }

    public static Device fromMap(Map<String, String> m) {
        return new Device(m.get("family"), m.get("brand"), m.get("model"));
    }
}
