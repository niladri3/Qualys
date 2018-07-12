package com.qualys.nac.util;

import com.qualys.nac.model.MessageType;
import com.qualys.nac.model.management.State;

/**
 * Util class to compare the state and URI and return the true or false to state whether to allow or disallow the
 * request, respectively.
 */
public class RequestFilterUtil {

    public static boolean isRequestAllowed(String messageType, State scannerState) {
        if (null == messageType || messageType.isEmpty()) {
            return false;
        }

        // MessageType.INIT is always allowed
        if ((messageType.equals(MessageType.INIT)) || (messageType.equals(MessageType.VERSION)) || (messageType.equals(MessageType.POLL))) {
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
                        || messageType.equals(MessageType.MERGE))) {
            return false;
        }

        if (scannerState.equals(State.CONNECTED)) {
            return true;
        }

        return false;
    }
}
