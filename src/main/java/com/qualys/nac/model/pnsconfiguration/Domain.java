package com.qualys.nac.model.pnsconfiguration;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;
import java.util.Set;

/**
 * @author prokade
 */
@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@NoArgsConstructor
@AllArgsConstructor
public class Domain {
    String name;
    Long firstSeen;
    Long lastSeen;
    Long mergeCount;
    Boolean isSelected;
    Set<String> learntProtocols;

    public Domain(String name) {
        this.name = name;
    }

    public String getName() {
        return StringUtils.isEmpty(name) ? name : name.toLowerCase();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Domain domain = (Domain) o;
        return Objects.equals(name, domain.name);
    }

    @Override
    public int hashCode() {

        return Objects.hash(name);
    }
}
