package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.qualys.nac.model.management.network.Network;
import com.qualys.nac.util.SpringContextUtil;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.stream.Collectors;

import static com.qualys.nac.util.NACConstants.*;
import static com.qualys.nac.util.NetworkTagUtil.extractIpDetailsAndNetworkFromTag;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Tag {

    private String customerUuid;

    private Long tagId;

    private String id;

    private Boolean canBeSticky;

    private String name;

    private String defaultName;

    private Boolean deletable;

    private Boolean dynamicTagRuleExpires;

    private Boolean favorite;

    private Boolean inScope;

    private Boolean metaDataLocked;

    private Boolean removable;

    private String backgroundColor;

    private String dynamicTagRule;

    private String ipDetails;

    private Long parentId;

    private String dynamicTagEngine;

    private Set<Network> networks;

    private Date createdAt;

    private Date updatedAt;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Tag tag = (Tag) o;
        return tagId.equals(tag.tagId);

    }

    @Override
    public int hashCode() {
        return Objects.hashCode(tagId);
    }


    @JsonIgnore
    public Set<String> getNetworkUuids() {
        if (CollectionUtils.isEmpty(this.getNetworks()))
            return Collections.EMPTY_SET;

        return this.getNetworks().stream()
                .filter(Objects::nonNull)
                .map(Network::getUuid).collect(Collectors.toSet());
    }

    @JsonIgnore
    public Set<String> getSplitIPs() {
        if (StringUtils.isEmpty(ipDetails))
            return null;
        return Arrays.stream(ipDetails.trim().split("\\s*,\\s*")).collect(Collectors.toSet());
    }

    public void setIpDetailsAndNetworks() {


        if (DYNAMIC_TAG_ENGINE_NETWORK_RANGE.equals(this.getDynamicTagEngine())) {
            //set networks in tag from dynamic tag rule
            this.setIpDetails(this.getDynamicTagRule());
        } else if (DYNAMIC_TAG_ENGINE_NETWORK_RANGE_ENHANCED.equals(this.getDynamicTagEngine())) {
            //set networks in tag from dynamic tag rule
            Map<String, Object> networkIPDetails = extractIpDetailsAndNetworkFromTag(this.getDynamicTagRule());
            if (CollectionUtils.isEmpty(networkIPDetails)) {
                return;
            }
            if (networkIPDetails.containsKey(NETWORKS))
                this.setNetworks((Set<Network>) networkIPDetails.get(NETWORKS));

            if (networkIPDetails.containsKey(IPDETAILS)) {
                Set<String> ipDetailsSet = (Set<String>) networkIPDetails.get(IPDETAILS);
                this.setIpDetails(ipDetailsSet.stream().collect(Collectors.joining(",")));
            }
        }
    }

    @Override
    public String toString() {
        try {
            return SpringContextUtil.getObjectMapper().writeValueAsString(this);
        } catch (JsonProcessingException jpe) {
            return null;
        }
    }
}
