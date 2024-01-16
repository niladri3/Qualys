package com.qualys.nac.model.traffic;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DNS {
    private String queryType;
    private String query;
    private Set<Answer> answers;
}
