package com.qualys.nac.model.migrate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MigrateAttribute {

    private String leAssetId;

    private String leId;

    @Override
    public boolean equals(Object o) {

        if (o == this) return true;
        if (!(o instanceof MigrateAttribute)) {
            return false;
        }

        MigrateAttribute migrateAttribute = (MigrateAttribute) o;

        return (migrateAttribute.getLeAssetId().equals(leAssetId) && migrateAttribute.getLeId().equals(leId));
    }

    @Override
    public int hashCode() {
        return leAssetId.hashCode() + leId.hashCode();
    }
}

