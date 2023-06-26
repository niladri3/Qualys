package com.qualys.nac.model.configuration.general;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Set;

/**
 * @author mgujar
 * @date 16-05-2023
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CustomerAssetDataCollectionConsent implements Serializable {

    private static final long serialVersionUID = -3310005201985313741L;

    private Set<String> sensorIds;
    /**
     * Consent provided by customer
     */
    private Boolean collectUnmappedFingerprints;

}
