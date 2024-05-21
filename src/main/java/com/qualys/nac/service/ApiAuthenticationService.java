package com.qualys.nac.service;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class ApiAuthenticationService {

    /**
     *
     * @param ApiUsername
     * @param ApiPassword
     * @param authorizationHeader
     *
     * Takes required username/password and the basic authorization-header string for the API that needs to be authorized.
     */
    public static boolean validateBasicAuthorizationHeader(String ApiUsername, String ApiPassword, String authorizationHeader){
        String base64Credentials = authorizationHeader.substring("Basic".length()).trim();
        String credentials = new String(Base64.getDecoder().decode(base64Credentials), StandardCharsets.UTF_8);
        final String[] values = credentials.split(":", 2);
        String user = values[0];
        String pwd = values[1];
        return user.equals(ApiUsername) && pwd.equals(ApiPassword);
    }

}
