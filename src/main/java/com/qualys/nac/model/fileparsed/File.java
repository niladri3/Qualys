package com.qualys.nac.model.fileparsed;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class File {
    private Long fileCreationDate;
    private Long fileModificationDate ;
    private String hash1;
    private String fileName;
    private String extension;
    private Long timeStamp;
    private String fileManufacturer;
    private String hash2;
    private String fileVersion;
}
