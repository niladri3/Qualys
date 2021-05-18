package com.qualys.nac.model.management.network;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Objects;
import java.util.Set;

/**
 * @author prokade
 */
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class Network {

    private Long id;

    private String uuid;

    private String name;

    private Set<String> ipDetails;


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Network network = (Network) o;
        return Objects.equals(uuid, network.uuid);
    }

    @Override
    public int hashCode() {

        return Objects.hash(uuid);
    }
}
