package com.qualys.nac.model;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public enum MessageType {
    DISCOVERY("/discovery"),
    MERGE("/merge"),
    TRAFFIC("/traffic"),
    INIT("/init"),
    HEALTH("/scannerhealth"),
    EVENT("/events"),
    LOG("/logs"),
    VERSION("/version"),
    POLL("/poll"),
    FACTORY_RESET("/factoryreset"),
    IP_RELEASE("/iprelease");

    private String servletPath;

    private static class MessageTypeMap {
        private static Map<String, MessageType> servletPathMessageTypeMap = new ConcurrentHashMap<>();
    }

    MessageType(String servletPath) {
        this.servletPath = servletPath;
        MessageTypeMap.servletPathMessageTypeMap.put(servletPath, this);
    }

    public String getServletPath() {
        return this.servletPath;
    }

    /**
     * Get the {@link MessageType} using it's servletPath.
     *
     * @param servletPath Servlet Path for which the {@link MessageType} is to be searched.
     * @return MessageType for the given servletPath if found else null.
     */
    public static MessageType getMessageTypeByServletPath(String servletPath) {
        return MessageTypeMap.servletPathMessageTypeMap.get(servletPath);
    }
}
