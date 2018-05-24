package com.qualys.nac.model.merge;

import lombok.Data;

@Data
public class AssetMerge {

    private String from;

    private String to;

    @Override
    public boolean equals(Object o) {

        if (o == this) return true;
        if (!(o instanceof AssetMerge)) {
            return false;
        }

        AssetMerge assetMerge = (AssetMerge) o;

        return (assetMerge.getFrom().equals(from) && assetMerge.getTo().equals(to));
    }

    @Override
    public int hashCode() {
        return from.hashCode() + to.hashCode();
    }
}

