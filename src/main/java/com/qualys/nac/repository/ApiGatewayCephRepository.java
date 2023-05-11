package com.qualys.nac.repository;

import com.qualys.common.logging.service.Logger;
import com.qualys.common.logging.service.LoggingService;
import com.qualys.nac.config.CephRetryConfiguration;
import com.qualys.platform.libraries.s3client.client.QS3Client;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.core.ResponseBytes;
import software.amazon.awssdk.services.s3.model.*;

import javax.annotation.PostConstruct;
import java.io.InputStream;

@Slf4j
@Repository
public class ApiGatewayCephRepository {

    @Autowired
    private LoggingService loggingService;

    private Logger logger;

    @Autowired
    private CephRetryConfiguration retryConfiguration;

    @Autowired(required = false)
    @Qualifier("apiGatewayS3Client")
    private QS3Client apiGatewayS3Client;

    @PostConstruct
    void init() {
        logger = loggingService.getLogger(this.getClass());
    }

    /**
     * This method ensures that specified bucket is present or else creates one
     *
     * @param bucketName
     */

    public void ensureBucket(String bucketName) {
        HeadBucketRequest headBucketRequest = HeadBucketRequest.builder()
                .bucket(bucketName)
                .build();
        try {
            apiGatewayS3Client.headBucket(headBucketRequest).sdkHttpResponse().statusCode();
            //If bucket not present QS3Client throws NoSuchBucket Exception
        } catch (NoSuchBucketException e) {
            CreateBucketRequest createBucketRequest = CreateBucketRequest
                    .builder()
                    .bucket(bucketName)
                    .createBucketConfiguration(CreateBucketConfiguration.builder()
                            .locationConstraint("")
                            .build())
                    .acl(BucketCannedACL.PUBLIC_READ_WRITE)
                    .build();
            apiGatewayS3Client.createBucket(createBucketRequest);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteBucket(String bucketName) {

        //TODO revisit this method for batch delete
        ListObjectsResponse objects = apiGatewayS3Client.listObjects(ListObjectsRequest.builder().bucket(bucketName).build());
        do {
            for (S3Object objectSummary : objects.contents()) {

                String key = objectSummary.key();
                apiGatewayS3Client.deleteObject(DeleteObjectRequest.builder().bucket(bucketName).key(key).build());
                logger.info("Object : {} inside the bucket : {} has been deleted", key, bucketName);

            }
        } while (objects.isTruncated());
        apiGatewayS3Client.deleteBucket(DeleteBucketRequest.builder().bucket(bucketName).build());
        logger.info("Bucket : {} has been deleted", bucketName);
    }

    public InputStream fetchData(String bucketName, String fileName) {

        if (StringUtils.isEmpty(bucketName) || StringUtils.isEmpty(fileName))
            return null;

        ResponseBytes<GetObjectResponse> responseInputStream = apiGatewayS3Client.getObjectAsBytes(GetObjectRequest.builder().bucket(bucketName).key(fileName).build());
        return responseInputStream.asInputStream();
    }

}
