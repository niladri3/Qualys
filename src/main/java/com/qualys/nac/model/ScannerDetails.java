package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ScannerDetails {
    private String scannerId;
    private String scannerName;
    private String ipAddress;
    private String networkUuid;

    @JsonIgnore
    public Set<String> getIpAddressesSet() {
        if (StringUtils.isEmpty(ipAddress))
            return null;

        return Arrays.stream(this.getIpAddress().split("\\s*,\\s*")).collect(Collectors.toSet());
    }
}
