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
    Long fileCreationDate;
    Long fileLastModifiedDate;
    String hash1;
    String fileName;
    String extension;
    Long timeStamp;
    String fileManufacturer;
    String hash2;
}
