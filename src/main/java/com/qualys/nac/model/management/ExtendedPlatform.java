package com.qualys.nac.model.management;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExtendedPlatform {

    private String vCenterId;

    @JsonProperty("Kind")
    private String kind;

    @JsonProperty("Version")
    private String version;

    @JsonProperty("Vendor")
    private String vendor;

    @JsonProperty("Locale")
    private String locale;
}
