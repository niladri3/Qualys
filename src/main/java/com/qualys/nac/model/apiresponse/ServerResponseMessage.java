package com.qualys.nac.model.apiresponse;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.Date;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ServerResponseMessage {
    private int code;
    private String errorCode;
    private String message;
    private Long timestamp = new Date().getTime();

    public ServerResponseMessage(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public ServerResponseMessage(int code, String errorCode, String message) {
        this.code = code;
        this.errorCode = errorCode;
        this.message = message;
    }
}
