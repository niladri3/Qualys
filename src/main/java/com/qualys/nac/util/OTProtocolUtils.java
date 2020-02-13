package com.qualys.nac.util;

import com.qualys.nac.model.traffic20.Type;

import java.util.Set;

/**
 * Util class to identify whether the given app protocol is OT Protocol or not.
 */
public class OTProtocolUtils {

    /**
     * Returns true if either of the value in the set of appProtocols is OT Protocol or not.
     *
     * @param appProtocols Set of {@link Type}
     * @return true for OT Protocol, false otherwise.
     */
    public static boolean isOTEndpoint(Set<Type> appProtocols) {
        if (null == appProtocols || appProtocols.isEmpty()) {
            return false;
        }

        for (Type appProtocol : appProtocols) {
            switch (appProtocol) {
                case BACNET:
                case ENIP:
                case S7:
                case PROFINET:
                case LLDP:
                case MODBUS:
                case S7PLUS:
                case CIP:
                    return true;
            }
        }
        return false;
    }
}
