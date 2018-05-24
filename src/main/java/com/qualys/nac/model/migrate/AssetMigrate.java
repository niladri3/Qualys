package com.qualys.nac.model.migrate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AssetMigrate {

    private MigrateAttribute from;

    private MigrateAttribute to;

    @Override
    public boolean equals(Object o) {

        if (o == this) return true;
        if (!(o instanceof AssetMigrate)) {
            return false;
        }

        AssetMigrate assetMerge = (AssetMigrate) o;

        return (assetMerge.getFrom().equals(from) && assetMerge.getTo().equals(to));
    }

    @Override
    public int hashCode() {
        return from.hashCode() + to.hashCode();
    }
}

