package com.qualys.nac.model.purge;

import com.qualys.nac.model.DeleteReason;
import com.qualys.nac.model.osdevicev2.assetfeed.Event;

import java.util.UUID;

public class AssetDeletePayload {

    private UUID id;
    private String leId;
    private String assetUuid;
    private Event event;
    private Long timestamp;
    private DeleteReason deleteReason;
}
