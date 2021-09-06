package com.qualys.nac.model.management.network;

<<<<<<< Updated upstream
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Objects;
=======
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.Tag;
import lombok.*;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.stream.Collectors;

import static com.qualys.nac.util.NACConstants.NETWORK_ID;
import static com.qualys.nac.util.NACConstants.NETWORK_NAME;
>>>>>>> Stashed changes

/**
 * @author prokade
 */
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class Network {

    private Long id;

    private String uuid;

    private String name;

<<<<<<< Updated upstream
=======
    //private Set<String> ipDetails;

    private Set<Tag> tags;

    public Set<String> getIpDetails() {
        if (CollectionUtils.isEmpty(tags))
            return null;

        return tags.stream().filter(tag -> StringUtils.isNotEmpty(tag.getIpDetails()))
                .map(tag -> Arrays.stream(tag.getIpDetails().trim().split("\\s*,\\s*"))
                        .filter(StringUtils::isNotEmpty)
                        .collect(Collectors.toSet()))
                .flatMap(Collection::stream).collect(Collectors.toSet());

    }

    public Map<String, String> formAttributesMap() {
        Map<String, String> attributesMap = new HashMap<>();
        if (null != this.getId())
            attributesMap.put(NETWORK_ID, String.valueOf(this.getId()));

        if (!StringUtils.isEmpty(this.getName()))
            attributesMap.put(NETWORK_NAME, this.getName());
        return attributesMap;
    }

    public void formNetwork(Map<String, String> attributesMap) {
        if (CollectionUtils.isEmpty(attributesMap))
            return;

        this.setId(!StringUtils.isEmpty(attributesMap.get(NETWORK_ID)) ? Long.valueOf(attributesMap.get(NETWORK_ID)) : null);
        this.setName(attributesMap.get(NETWORK_NAME));

    }
>>>>>>> Stashed changes

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Network network = (Network) o;
        return Objects.equals(uuid, network.uuid);
    }

    @Override
    public int hashCode() {

        return Objects.hash(uuid);
    }
}
