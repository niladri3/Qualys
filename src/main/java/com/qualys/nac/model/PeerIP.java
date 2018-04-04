package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PeerIP {

    private String value;

    private int count;

    private Long packets;

    private Long bytes;

    private Double timestamp;

    private Long lastSeen;

    @Override
    public boolean equals(Object o) {

        if (o == this) return true;
        if (!(o instanceof PeerIP)) {
            return false;
        }

        PeerIP peerIP = (PeerIP) o;

        return peerIP.value.equals(value);
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }
}
