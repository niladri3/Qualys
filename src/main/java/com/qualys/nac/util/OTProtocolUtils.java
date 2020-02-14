package com.qualys.nac.util;

import com.qualys.nac.model.traffic20.Type;

import java.util.HashSet;
import java.util.Set;

import static com.qualys.nac.util.NACConstants.*;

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
                case PROFINET_DCE_RPC:
                case LLDP:
                case MODBUS:
                case S7PLUS:
                case CIP:
                    return true;
            }
        }
        return false;
    }

    /**
     * Returns the formatted string based on the given {@link Set} of {@link Type} of AppProtocols if and only if those
     * are OT (Operation Technology) Protocols.
     *
     * @param appProtocols Set of {@link Type} containing application protocols.
     * @param protocol     Optional value of Transport protocol.
     * @return Formatted string if appProtocol contains at least one OT Protocol, null otherwise.
     */
    public static String getOTProtocolInfo(Set<Type> appProtocols, String protocol) {
        if (null == appProtocols || appProtocols.isEmpty()) {
            return null;
        }

        Set<String> otProtocolsSet = new HashSet<>();

        for (Type appProtocol : appProtocols) {
            switch (appProtocol) {
                case BACNET:
                    otProtocolsSet.add(BACNET);
                    break;

                case ENIP:
                case CIP:
                    otProtocolsSet.add(ETHERNET_IP);
                    break;

                case S7:
                case S7PLUS:
                    otProtocolsSet.add(SIEMENS);
                    break;

                case PROFINET:
                case PROFINET_DCE_RPC:
                    otProtocolsSet.add(PROFINET);
                    break;

                case MODBUS:
                    if (null != protocol && !protocol.isEmpty()) {
                        otProtocolsSet.add(MODBUS + SPACE_SEPARATOR + protocol.toUpperCase());
                    } else {
                        otProtocolsSet.add(MODBUS);
                    }
                    break;
            }
        }
/*
        if (!otProtocolsSet.isEmpty()) {
            if (otProtocolsSet.contains(SIEMENS)) {
                protocolInfo = SIEMENS;
                otProtocolsSet.remove(SIEMENS);
            }

            if (!otProtocolsSet.isEmpty()) {
                String otProtocolStr = PROTOCOL + PROTOCOL_COLON_SEPARATOR + String.join(OT_PROTOCOL_NAME_SEPARATOR, otProtocolsSet);
                if (null == protocolInfo) {
                    protocolInfo = otProtocolStr;
                } else {
                    protocolInfo = protocolInfo + otProtocolStr;
                }
            }
        }
*/

        return formProtocolInfo(otProtocolsSet);
    }

    private static String formProtocolInfo(Set<String> otProtocolsSet) {
        if (otProtocolsSet.isEmpty()) {
            return null;
        }

        String protocolInfo = null;

        if (otProtocolsSet.contains(SIEMENS)) {
            protocolInfo = SIEMENS;
            otProtocolsSet.remove(SIEMENS);
        }

        if (!otProtocolsSet.isEmpty()) {
            String otProtocolStr = PROTOCOL + PROTOCOL_COLON_SEPARATOR + String.join(OT_PROTOCOL_NAME_SEPARATOR, otProtocolsSet);
            if (null == protocolInfo) {
                protocolInfo = otProtocolStr;
            } else {
                protocolInfo = protocolInfo + OT_PROTOCOL_NAME_SEPARATOR + otProtocolStr;
            }
        }

        return protocolInfo;
    }
}
