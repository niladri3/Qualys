package com.qualys.nac.model.purge;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.DeleteReason;
import com.qualys.nac.model.Source;
import com.qualys.nac.model.osdevicev2.assetfeed.Event;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AssetDeletePayload {

    private UUID id;
    private String leId;
    private String assetUuid;
    private Event event;
    private Long timestamp;
    private Source source;
    private DeleteReason deleteReason;
}
