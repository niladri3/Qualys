package com.qualys.nac.util;

import com.qualys.nac.model.traffic20.Type;
import org.apache.commons.lang3.StringUtils;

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
                case MODBUS:
                case S7PLUS:
                case CIP:
                case DNP3:
                case MQTT:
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

        if (appProtocols.contains(Type.S7) || appProtocols.contains(Type.S7PLUS)) {
            return SIEMENS;
        }

        boolean isProtocolAdded = false;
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

                case PROFINET:
                case PROFINET_DCE_RPC:
                    otProtocolsSet.add(PROFINET);
                    break;

                case MODBUS:
                    if (StringUtils.isNotEmpty(protocol) && !isProtocolAdded) {
                        otProtocolsSet.add(MODBUS + SPACE_SEPARATOR + protocol.toUpperCase());
                        isProtocolAdded = true;
                    } else {
                        otProtocolsSet.add(MODBUS);
                    }
                    break;

                case DNP3:
                    if (StringUtils.isNotEmpty(protocol) && !isProtocolAdded) {
                        otProtocolsSet.add(DNP3 + SPACE_SEPARATOR + protocol.toUpperCase());
                        isProtocolAdded = true;
                    } else {
                        otProtocolsSet.add(DNP3);
                    }
                    break;

                case MQTT:
                    otProtocolsSet.add(MQTT);
                    break;

            }
        }

        String protocolInfo = null;
        if (!otProtocolsSet.isEmpty()) {
            protocolInfo = PROTOCOL + PROTOCOL_COLON_SEPARATOR + String.join(OT_PROTOCOL_NAME_SEPARATOR, otProtocolsSet);
        }

        return protocolInfo;
    }
}
