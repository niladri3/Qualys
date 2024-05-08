package com.qualys.nac.model.fileparsed;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author prokade
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FileParsingPayload {

    private FileParsedAssets fileParsedAssets;
    private String customerUuid;
    private Action action;
}
