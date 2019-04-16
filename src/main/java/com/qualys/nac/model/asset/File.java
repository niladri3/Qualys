package com.qualys.nac.model.asset;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@Data
public class File {

    private String name;

    private String downloadUrl;
}
