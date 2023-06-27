package com.qualys.nac.repository;

import com.qualys.platform.libraries.s3client.client.QS3Client;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Slf4j
@Repository
public class CephRepository extends MasifRepository {


    @Autowired
    public CephRepository(@Qualifier("nacS3Client") Optional<QS3Client> qs3Client) {
        qs3Client.ifPresent(client -> this.qs3Client = client);
    }
}
