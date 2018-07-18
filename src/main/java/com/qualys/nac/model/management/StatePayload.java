package com.qualys.nac.model.management;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class StatePayload {
    private String customerUuid;
    private String activationCode;
    private String apiPassword;
    private State state;
    private String name;
    private String location;
}
