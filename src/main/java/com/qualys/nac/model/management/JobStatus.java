package com.qualys.nac.model.management;

public enum JobStatus {
    UNPROCESSED(1),
    RECEIVED(2),
    SUBMITTED(3),
    INPROGRESS(4),
    SUCCESS(5),
    FAILED(6),
    DUMMY(7);

    private int status;

    private JobStatus(int i){

        this.status = i;
    }

    public int getStatus() {
        return status;
    }

}
