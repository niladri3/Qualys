package com.qualys.nac.model.configuration;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Details {

    private List<String> ipAddresses;

    private List<String> macAddresses;

    private List<String> fqdns;
}
