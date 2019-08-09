package com.qualys.nac.model.parser;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.*;

import java.util.Map;
import java.util.Objects;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class OS {

    @JsonIgnore
    private static final ObjectMapper objectMapper = new ObjectMapper();
    @Getter
    @Setter
    public String family, major, minor, patch, patchMinor;

    public static OS fromMap(Map<String, String> m) {
        return new OS(m.get("family"), m.get("major"), m.get("minor"), m.get("patch"), m.get("patch_minor"));
    }

    @Override
    public String toString() {
        String json = "";
        try {
            json = objectMapper.writeValueAsString(this);
        } catch (Exception e) {

        }
        return json;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OS os = (OS) o;
        return Objects.equals(family, os.family) &&
                Objects.equals(major, os.major) &&
                Objects.equals(minor, os.minor) &&
                Objects.equals(patch, os.patch) &&
                Objects.equals(patchMinor, os.patchMinor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(family, major, minor, patch, patchMinor);
    }
}
