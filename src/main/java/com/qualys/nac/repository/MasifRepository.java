package com.qualys.nac.repository;

import com.qualys.common.logging.service.Logger;
import com.qualys.common.logging.service.LoggingService;
import com.qualys.nac.error.NACCommonErrorCode;
import com.qualys.platform.libraries.s3client.client.QS3Client;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.retry.support.RetryTemplate;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.core.ResponseBytes;
import software.amazon.awssdk.core.exception.SdkClientException;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.model.*;

import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.util.concurrent.atomic.AtomicReference;

@Slf4j
@Repository
public class MasifRepository {

    @Autowired
    private LoggingService loggingService;

    private Logger logger;

    @Autowired
    @Qualifier("cephRetryTemplate")
    private RetryTemplate cephRetryTemplate;

    protected QS3Client qs3Client;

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
            qs3Client.headBucket(headBucketRequest).sdkHttpResponse().statusCode();
            //If bucket not present Qqs3Client throws NoSuchBucket Exception
        } catch (NoSuchBucketException e) {
            CreateBucketRequest createBucketRequest = CreateBucketRequest
                    .builder()
                    .bucket(bucketName)
                    .createBucketConfiguration(CreateBucketConfiguration.builder()
                            .locationConstraint("")
                            .build())
                    .build();
            qs3Client.createBucket(createBucketRequest);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void ensureBucket(String bucketName, Integer ttl) {
        HeadBucketRequest headBucketRequest = HeadBucketRequest.builder()
                .bucket(bucketName)
                .build();
        try {
            qs3Client.headBucket(headBucketRequest).sdkHttpResponse().statusCode();
            //If bucket not present Qqs3Client throws NoSuchBucket Exception
        } catch (NoSuchBucketException e) {
            CreateBucketRequest createBucketRequest = CreateBucketRequest
                    .builder()
                    .bucket(bucketName)
                    .createBucketConfiguration(CreateBucketConfiguration.builder()
                            .locationConstraint("")
                            .build())
                    .build();
            qs3Client.createBucket(createBucketRequest);
            LifecycleRule rule = LifecycleRule.builder()
                    .id(bucketName)
                    .expiration(LifecycleExpiration.builder().days(ttl).build())
                    .prefix("")
                    .status(ExpirationStatus.ENABLED)
                    .build();

            BucketLifecycleConfiguration bucketLifecycleConfiguration = BucketLifecycleConfiguration.builder().rules(rule).build();
            try {
                qs3Client.putBucketLifecycleConfiguration(PutBucketLifecycleConfigurationRequest.builder()
                        .bucket(bucketName)
                        .lifecycleConfiguration(bucketLifecycleConfiguration)
                        .build());
                logger.info("Bucket: {} has been setup with {} days of expiration.", bucketName, ttl);
            } catch (SdkClientException sce) {
                logger.error(NACCommonErrorCode.CEPH_WRITE_EXCEPTION, "Cannot set bucket: " + bucketName + " expiration time in ceph.", sce.getMessage(), sce);
                throw sce;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void bucketExists(String bucketName) {
        HeadBucketRequest headBucketRequest = HeadBucketRequest.builder()
                .bucket(bucketName)
                .build();
        try {
            qs3Client.headBucket(headBucketRequest).sdkHttpResponse().statusCode();
            //If bucket not present Qqs3Client throws NoSuchBucket Exception
        } catch (NoSuchBucketException e) {
            logger.error(NACCommonErrorCode.BUCKET_DOES_NOT_EXIST, bucketName);
            throw e;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteBucket(String bucketName) {

        //TODO revisit this method for batch delete
        ListObjectsResponse objects = qs3Client.listObjects(ListObjectsRequest.builder().bucket(bucketName).build());
        do {
            for (S3Object objectSummary : objects.contents()) {

                String key = objectSummary.key();
                qs3Client.deleteObject(DeleteObjectRequest.builder().bucket(bucketName).key(key).build());
                logger.info("Object : {} inside the bucket : {} has been deleted", key, bucketName);

            }
        } while (objects.isTruncated());
        qs3Client.deleteBucket(DeleteBucketRequest.builder().bucket(bucketName).build());
        logger.info("Bucket : {} has been deleted", bucketName);
    }

    public InputStream fetchData(String bucketName, String fileName) {

        if (StringUtils.isEmpty(bucketName) || StringUtils.isEmpty(fileName))
            return null;

        AtomicReference<InputStream> inputStream = new AtomicReference<>();
        cephRetryTemplate.execute(retryContext -> {
            ResponseBytes<GetObjectResponse> responseInputStream = qs3Client.getObjectAsBytes(GetObjectRequest.builder().bucket(bucketName).key(fileName).build());

            inputStream.set(responseInputStream.asInputStream());
            return null;
        });

        return inputStream.get();
    }

    public URL generateUrlRequest(String bucketName, String fileName) {

        if (StringUtils.isEmpty(bucketName)) {
            logger.info("Bucket name is null or empty.");
        }
        if (StringUtils.isEmpty(fileName)) {
            logger.info("File name is null or empty in the given request for the bucket [{}]", bucketName);
        }
        URL url = qs3Client.utilities().getUrl(GetUrlRequest.builder().bucket(bucketName).key(fileName)
                .endpoint(URI.create(qs3Client.getS3ClientProperties().getEndpoint())).build());
        logger.info("Download URL: {} has been generated for the file: {} in the bucket: {}", url, fileName, bucketName);
        return url;
    }

    /**
     * @param bucketName
     * @param bytes
     * @param fileName
     */
    public void uploadFileToCeph(String bucketName, byte[] bytes, String fileName) {
        try {
            PutObjectRequest putObjectRequest = PutObjectRequest.builder().bucket(bucketName).key(fileName)
                    .acl(ObjectCannedACL.PUBLIC_READ).build();
            qs3Client.putObject(putObjectRequest, RequestBody.fromBytes(bytes));

            logger.info("File:{} has been saved in the bucket : {}", fileName, bucketName);
        } catch (SdkClientException sce) {
            logger.error(NACCommonErrorCode.CEPH_WRITE_EXCEPTION,
                    "Cannot upload file: " + fileName + " in bucket : " + bucketName + " in ceph.", sce.getMessage(),
                    sce);
            throw sce;
        } catch (Exception e) {
            logger.error(NACCommonErrorCode.OPERATION_FAILED_ERROR, e);
            throw e;
        }
    }
}
