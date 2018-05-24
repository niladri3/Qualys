package com.qualys.nac.model.migrate;

import lombok.Data;

@Data
public class AssetMigrate {

    private String from;

    private String to;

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

