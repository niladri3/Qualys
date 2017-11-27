package com.qualys.nac.util;

public class ParserConstants {

    public enum ErrorType {
        CERTIFCATE_KAKFA("CERTIFICATE_PAYLOAD_PROCESSOR"), ASSET_KAKFA("ASSET_PAYLOAD_PROCESSOR"),
        ELASTIC("ELASTIC_PROCESSOR");

        String value;

        ErrorType(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }

}
