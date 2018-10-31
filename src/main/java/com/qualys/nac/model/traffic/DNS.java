package com.qualys.nac.model.traffic;

import lombok.Data;

import java.util.Map;
import java.util.Set;

@Data
public class DNS {
    private String queryType;
    private String query;
    private Set<Answer> answers;
}
