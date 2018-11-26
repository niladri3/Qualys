package com.qualys.nac.model.discovery;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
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
        if (null != operatingSystem.name) {
            return (operatingSystem.name.equalsIgnoreCase(name));
        }
        return false;
    }

    @Override
    public int hashCode() {
        return null != name ? name.toLowerCase().hashCode() : 0;
    }
}
