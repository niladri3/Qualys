package com.qualys.nac.model.discovery;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OperatingSystem {
    private String name;
    private String family;
    private String major;
    private String minor;
    private String patch;
    private String patchMinor;

    private Double score;

    public OperatingSystem(String name, Double score) {
        this.name = name;
        this.score = score;
    }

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
