package com.qualys.nac.util;

import com.qualys.nac.model.MessageType;
import com.qualys.nac.model.management.State;

/**
 * Util class to compare the state and URI and return the true or false to state whether to allow or disallow the
 * request, respectively.
 */
public class AuthorizationUtil {

    /**
     * @param messageType  {@link MessageType} for the type of message received from Passive Scanner.
     * @param scannerState State of the Passive Scanner.
     * @return true: If the request is authorized , false otherwise.
     */
    public static boolean isRequestAuthorized(MessageType messageType, State scannerState) {
        if (null == messageType) {
            return false;
        }

        // MessageType.INIT, MessageType.FACTORY_RESET, MessageType.VERSION are  always allowed
        if ((messageType.equals(MessageType.INIT)) || (messageType.equals(MessageType.FACTORY_RESET)) ||(messageType.equals(MessageType.VERSION))) {
            return true;
        }

        if (null == scannerState) {
            return false;
        }

        if (scannerState.equals(State.ACTIVE)) {
            return true;
        }

        if (!scannerState.equals(State.ACTIVE) &&
                (messageType.equals(MessageType.DISCOVERY) || messageType.equals(MessageType.TRAFFIC)
                        || messageType.equals(MessageType.MERGE) || messageType.equals(MessageType.IP_RELEASE))) {
            return false;
        }

        if (scannerState.equals(State.CONNECTED)) {
            return true;
        }

        return false;
    }
}
