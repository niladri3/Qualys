package com.qualys.nac.model.management.network;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.util.Set;

/**
 * @author prokade
 */
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@ToString
@JsonInclude(JsonInclude.Include.NON_NULL)
public class NetworkInfo {

    private NetworkEventType eventType;
    Set<Network> networks;

}
