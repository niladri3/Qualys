package com.qualys.nac.model.sensor;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.util.CollectionUtils;

import java.util.Set;

/**
 * @author prokade
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class NPSExcludeConfig {

    private Set<String> excludedHostnames;
    private Set<String> excludedMacs;
    private Set<String> excludedIps;

    @Override
    public String toString() {
        try {
            return new ObjectMapper().writeValueAsString(this);
        } catch (JsonProcessingException jpe) {
            return null;
        }
    }

    @JsonIgnore
    public boolean allConfigsNullOrEmpty() {
        return CollectionUtils.isEmpty(excludedIps) && CollectionUtils.isEmpty(excludedHostnames)
                && CollectionUtils.isEmpty(excludedMacs);

    }
}
