package com.qualys.nac.repository;

import com.qualys.common.logging.service.Logger;
import com.qualys.common.logging.service.LoggingService;
import com.qualys.nac.config.CephConfiguration;
import com.qualys.nac.error.NACCommonErrorCode;
import com.qualys.platform.libraries.s3client.client.QS3Client;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.core.ResponseBytes;
import software.amazon.awssdk.core.exception.SdkClientException;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.model.*;

import javax.annotation.PostConstruct;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;

@Slf4j
@Repository
public class CephRepository {

    @Autowired
    private LoggingService loggingService;

    Logger logger;

    @Autowired
    CephConfiguration cephConfiguration;

    @Autowired(required = false)
    private QS3Client client;

    @PostConstruct
    void init() {
        logger = loggingService.getLogger(this.getClass());
    }

    public void createBucket(String bucketName) {
        client.createBucket(CreateBucketRequest.builder().bucket(bucketName).build());
        logger.info("New bucket {} got created", bucketName);
    }

    public boolean checkBucketExists(String bucketName) {
        try {
            client.getBucketAcl(GetBucketAclRequest.builder().bucket(bucketName).build());
            return true;
        } catch (Exception e) {
            logger.info("Bucket : {} doesn't exist in ceph", bucketName);
            return false;
        }
    }

    public void setBucketRules(String bucketName) {

        LifecycleRule rule = LifecycleRule.builder()
                .id("rule")
                // .expiration(LifecycleExpiration.builder().days(ttl).build())
                .prefix("")
                .status(ExpirationStatus.ENABLED)
                .build();

        BucketLifecycleConfiguration bucketLifecycleConfiguration = BucketLifecycleConfiguration.builder().rules(rule).build();
        try {
            client.putBucketLifecycleConfiguration(PutBucketLifecycleConfigurationRequest.builder()
                    .bucket(bucketName)
                    .lifecycleConfiguration(bucketLifecycleConfiguration)
                    .build());
            logger.info("Bucket: {} has been setup with in ceph", bucketName);
        } catch (Exception e) {
            logger.error(NACCommonErrorCode.OPERATION_FAILED_ERROR, e);
            throw e;
        }
    }

    public void deleteBucket(String bucketName) {

        //TODO revisit this method for batch delete
        ListObjectsResponse objects = client.listObjects(ListObjectsRequest.builder().bucket(bucketName).build());
        do {
            for (S3Object objectSummary : objects.contents()) {

                String key = objectSummary.key();
                client.deleteObject(DeleteObjectRequest.builder().bucket(bucketName).key(key).build());
                logger.info("Object : {} inside the bucket : {} has been deleted", key, bucketName);

            }
        } while (objects.isTruncated());
        client.deleteBucket(DeleteBucketRequest.builder().bucket(bucketName).build());
        logger.info("Bucket : {} has been deleted", bucketName);
    }

    public InputStream fetchData(String bucketName, String fileName) throws IOException {

        if (StringUtils.isEmpty(bucketName) || StringUtils.isEmpty(fileName))
            return null;

        ResponseBytes<GetObjectResponse> responseInputStream = client.getObjectAsBytes(GetObjectRequest.builder().bucket(bucketName).key(fileName).build());
        return responseInputStream.asInputStream();
    }

    public URL generateUrlRequest(String bucketName, String fileName) {

        if (StringUtils.isEmpty(bucketName)) {
            logger.info("Bucket name is null or empty.");
        }
        if (StringUtils.isEmpty(fileName)) {
            logger.info("File name is null or empty in the given request for the bucket [{}]", bucketName);
        }
        URL url = client.utilities().getUrl(GetUrlRequest.builder().bucket(bucketName).key(fileName).endpoint(URI.create(client.getS3ClientProperties().getEndpoint())).build());
        logger.info("Download URL: {} has been generated for the file: {} in the bucket: {}", url, fileName, bucketName);
        return url;
    }

    public void uploadData(String bucketName, String filePath, InputStream inputStream) throws IOException {

        if (StringUtils.isEmpty(bucketName) || StringUtils.isEmpty(filePath) || null == inputStream || inputStream.available() == 0)
            return;

        try {
            cephConfiguration.retryCephTemplate().execute(retryContext -> {
                PutObjectRequest putObjectRequest = PutObjectRequest.builder().bucket(bucketName).key(filePath).acl(ObjectCannedACL.PUBLIC_READ).build();
                client.putObject(putObjectRequest, RequestBody.fromInputStream(inputStream, inputStream.available()));
                logger.info("File has been saved at path: {} in the bucket: {}", filePath, bucketName);
                return null;
            });
        } catch (SdkClientException sce) {
            logger.error(NACCommonErrorCode.CEPH_WRITE_EXCEPTION,
                    "Cannot upload file: " + filePath + " in bucket : " + bucketName + " in ceph.", sce.getMessage(),
                    sce);
            throw sce;
        } catch (Exception e) {
            logger.error(NACCommonErrorCode.OPERATION_FAILED_ERROR, e);
            throw e;
        }
    }
}
