package com.qualys.nac.model.discovery;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OperatingSystem {
    private String name;
    private Double score;

    @Override
    public boolean equals(Object o) {

        if (o == this) return true;
        if (!(o instanceof OperatingSystem)) {
            return false;
        }

        OperatingSystem operatingSystem = (OperatingSystem) o;
        return (operatingSystem.name.equals(name));
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}
