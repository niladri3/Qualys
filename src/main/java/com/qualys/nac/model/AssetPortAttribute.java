package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AssetPortAttribute {

    private String type;
    private int value;
    private Long count;
    private Long timestamp;
    private List<AssetStringAttribute> addresses;

}
