package com.qualys.nac.model.management.network;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.qualys.nac.model.Tag;
import com.qualys.nac.util.SpringContextUtil;
import lombok.*;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.stream.Collectors;

import static com.qualys.nac.util.NACConstants.NETWORK_ID;
import static com.qualys.nac.util.NACConstants.NETWORK_NAME;

/**
 * @author prokade
 */
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Network {

    private Long id;

    private String uuid;

    private String name;

    private Set<Tag> tags;

    /*private Set<String> ipDetails;
     */
    // private Map<Long, Set<String>> tagIpDetails;

    @JsonIgnore
    public Set<String> getIpDetails() {
        if (CollectionUtils.isEmpty(tags))
            return null;

        return tags.stream().map(Tag::getSplitIPs)
                .filter(Objects::nonNull)
                .flatMap(Collection::stream)
                .collect(Collectors.toSet());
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

    @Override
    public String toString() {
        try {
            return SpringContextUtil.getObjectMapper().writeValueAsString(this);
        } catch (JsonProcessingException jpe) {
            return null;
        }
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
