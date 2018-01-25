package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AssetMacAttribute {

    private String value;
    private Long count;
    private Long timestamp;
    private String ouiVendor;

}
