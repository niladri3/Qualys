package com.qualys.nac.model.pnsconfiguration;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.LogLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class GeneralLogLevel {

    private LogLevel assetCollector;
    private LogLevel assetCache;
    private LogLevel healthReporter;
    private LogLevel cloudConnector;
    private LogLevel bro;
    private LogLevel logDispatcher;
    private LogLevel watchdog;
    private LogLevel cloudLogs;

}
