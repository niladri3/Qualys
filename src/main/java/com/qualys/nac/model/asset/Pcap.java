package com.qualys.nac.model.asset;

import com.qualys.nac.model.management.JobStatus;

import java.util.List;

public class Pcap {

    private JobStatus status;

    private String error;

    private boolean capture;

    private String command;

    private Long timestamp;

    private List<File> files;
}
