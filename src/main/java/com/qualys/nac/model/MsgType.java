package com.qualys.nac.model;

/**
 * @author arathod
 * msgType to handle the payloads which are received from discovery websocket.
 */
public enum MsgType {
    INIT,
    APP_HEALTH,
    APP_EVENT,
    APP_LEARNT_INFO,
    NPS_CMD_ACK,
    PIM_EVENT
}
