package com.qualys.nac.model.internal;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Command {

    private String customerUuid;

    private String leId;

    private Long timestamp;

    private String command;

}
