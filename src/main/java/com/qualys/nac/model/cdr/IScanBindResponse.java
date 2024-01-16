package com.qualys.nac.model.cdr;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IScanBindResponse {

    private String dist_login;
    private String dist_password;
    private String dist_server;
    private String friendly_name;
    private String nochost_server;
    private String jobd_jei;
}
