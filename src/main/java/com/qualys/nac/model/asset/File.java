package com.qualys.nac.model.asset;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class File {

    private String name;

    private String downloadUrl;

    private Integer part;

    private Integer totalParts;

    private Long timestamp;
}
