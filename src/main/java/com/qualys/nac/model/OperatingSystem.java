package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OperatingSystem {
    private String name;
    private Double score;

    @Override
    public boolean equals(Object o) {

        if (o == this) return true;
        if (!(o instanceof PeerIP)) {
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
