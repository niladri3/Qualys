package com.qualys.nac.model.purge;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.Action;
import com.qualys.nac.model.DeleteReason;
import com.qualys.nac.model.Type;
import com.qualys.nac.model.osdevicev2.assetfeed.Event;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.Set;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UserDeletePayload {

    private UUID id;
    private String leId;
    private Long timestamp;
    private DeleteReason deleteReason;
    private Set<String> leAssetIds;
    private Action action;
    private Type type;

}
