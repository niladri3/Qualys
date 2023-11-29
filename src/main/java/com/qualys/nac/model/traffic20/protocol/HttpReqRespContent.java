package com.qualys.nac.model.traffic20.protocol;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class HttpReqRespContent {
    private String response;
    private String request;
    private String reqContentType;
    private String respContentType;
    private String method;
    private Long timestamp;
    private String uri;
    private Integer port;
}
