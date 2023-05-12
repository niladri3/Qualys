package com.qualys.nac.repository;

import com.qualys.common.logging.service.Logger;
import com.qualys.common.logging.service.LoggingService;
import com.qualys.nac.config.CephRetryConfiguration;
import com.qualys.platform.libraries.s3client.client.QS3Client;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Repository;

import javax.annotation.PostConstruct;

@Slf4j
@Repository
public class CephRepository extends MasifRepository {


    @Autowired
    public CephRepository(@Qualifier("nacS3Client") QS3Client qs3Client) {
        this.qs3Client = qs3Client;
    }
}
