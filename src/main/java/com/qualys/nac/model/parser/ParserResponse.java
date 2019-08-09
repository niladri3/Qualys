package com.qualys.nac.model.parser;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ParserResponse {
    @JsonIgnore
    private static final ObjectMapper objectMapper = new ObjectMapper();

    private Device device;
    private OS os;

    @Override
    public String toString() {
        String json = "";
        try {
            json = objectMapper.writeValueAsString(this);
        } catch (Exception e) {
        }
        return json;
    }
}
