package com.qualys.nac.model.management;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.qualys.nac.model.Action;
import com.qualys.nac.util.SpringContextUtil;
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

    @Override
    public String toString() {
        try {
            return SpringContextUtil.getObjectMapper().writeValueAsString(this);
        } catch (JsonProcessingException jpe) {
            return null;
        }
    }

}
