package com.qualys.nac.model.fileparsed;

import lombok.Data;

/**
 * @author prokade
 */
@Data
public class FileParsingPayload {

    private FileParsedAssets fileParsedAssets;
    private String customerUuid;
    private Action action;
}
