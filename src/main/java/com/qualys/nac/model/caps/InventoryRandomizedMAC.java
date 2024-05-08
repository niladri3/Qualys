package com.qualys.nac.model.caps;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;

import java.util.Set;

@Data
public class InventoryRandomizedMAC {

    private boolean defaultValue;

    private boolean readFromDB;

    private Set<String> excludeCustomersFromDefault;
}
