package com.qualys.nac.model.management;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.Action;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class FactoryResetMessage {

    @NonNull
    private Action action;

    private String activationCode;

    private String customerUuid;

    @NonNull
    private Long timestamp;

}
