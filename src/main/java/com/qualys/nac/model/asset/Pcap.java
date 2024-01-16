package com.qualys.nac.model.asset;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.management.JobStatus;
import lombok.*;

import java.util.List;


@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Pcap {

    private JobStatus status;

    private String message;

    private Boolean capture;

    private String command;

    private Long timestamp;

    private List<File> files;

}
