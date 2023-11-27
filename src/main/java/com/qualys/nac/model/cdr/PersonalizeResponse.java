package com.qualys.nac.model.cdr;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PersonalizeResponse {

    private String scanner_id;
    private String activation_code;
    private String bind_paswd;
    private String nochost;
    private String dist_server;
    private String jobd_server;
}
