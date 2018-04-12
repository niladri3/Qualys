package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import java.util.Set;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class L4Port {

    private int value;

    private String protocol;

    private int count;

    private Long packets;

    private Long bytes;

    private Long timestamp;

    private Long rxPkts;

    private Long txPkts;

    private Long rxBytes;

    private Long txBytes;

    private Set<PeerIP> peerIp;

    @Override
    public boolean equals(Object o) {

        if (o == this) return true;
        if (!(o instanceof PeerIP)) {
            return false;
        }

        L4Port l4Port = (L4Port) o;

        return (l4Port.value == value &&
                l4Port.protocol.equals(protocol));
    }

    @Override
    public int hashCode() {
        return protocol.hashCode() + value;
    }
}
