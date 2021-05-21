package com.qualys.nac.model.management.network;

import lombok.*;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import static com.qualys.nac.util.NACConstants.*;

/**
 * @author prokade
 */
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Network {

    private Long id;

    private String uuid;

    private String name;

    private Set<String> ipDetails;

    public Map<String, String> formAttributesMap() {
        Map<String, String> attributesMap = new HashMap<>();
        if (null != this.getId())
            attributesMap.put(NETWORK_ID, String.valueOf(this.getId()));

        if (!StringUtils.isEmpty(this.getName()))
            attributesMap.put(NETWORK_NAME, this.getName());
        return attributesMap;
    }

    public Network formNetwork(Map<String, String> attributesMap) {
        if (CollectionUtils.isEmpty(attributesMap))
            return null;

        return Network.builder()
                .uuid(attributesMap.get(NETWORK_UUID))
                .id(!StringUtils.isEmpty(attributesMap.get(NETWORK_ID)) ? Long.valueOf(attributesMap.get(NETWORK_ID)) : null)
                .name(attributesMap.get(NETWORK_NAME))
                .build();
    }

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
