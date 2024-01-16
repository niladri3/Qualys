package com.qualys.nac.model.cdr;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CDRProvisionDetailsPayload {

    private String name;
    private String location;
    private String platform;
}
