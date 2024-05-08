package com.qualys.nac.model.asset;

import com.qualys.nac.model.fileparsed.Component;
import com.qualys.nac.model.fileparsed.Rack;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * @author prokade
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FileParsedAttr {

    private Map<String, Rack> racks;
    private Map<String, Component> components;
    private Map<String, String> extensionAttrs;
}
