package com.qualys.nac.model.osdevicev2.migrate;

import lombok.*;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Attribute {

    private String name;

    private Long timestamp;
}
