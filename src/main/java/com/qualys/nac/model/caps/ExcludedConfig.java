package com.qualys.nac.model.caps;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.util.CollectionUtils;

import java.math.BigInteger;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

import static com.qualys.nac.util.IPAddressUtil.bigIntegerToIP;
import static com.qualys.nac.util.IPAddressUtil.longToIp;

/**
 * @author prokade
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExcludedConfig {
    private Set<String> excludedMacs;

    private BigInteger[][] excludedIps;


    public boolean isExcludedConfigEmpty() {
        return (null == excludedIps || excludedIps.length == 0) && CollectionUtils.isEmpty(excludedMacs);
    }

    public Set<String> getExcludedMacs() {
        if (CollectionUtils.isEmpty(excludedMacs))
            return excludedMacs;

        return excludedMacs.stream().map(String::toLowerCase).collect(Collectors.toSet());
    }

    public Set<String> getExcludedIpsString() {
        return null == excludedIps ? null :
                Arrays.stream(excludedIps).map(ipRange -> {
                            try {
                                return bigIntegerToIP(ipRange[0], true) + "-" + bigIntegerToIP(ipRange[1], true);
                            } catch (UnknownHostException e) {
                                throw new RuntimeException(e);
                            }
                        })
                        .collect(Collectors.toSet());
    }
}
