package com.qualys.nac.repository;

import com.qualys.common.logging.service.Logger;
import com.qualys.common.logging.service.LoggingService;
import com.qualys.nac.config.CephRetryConfiguration;
import com.qualys.nac.error.NACCommonErrorCode;
import com.qualys.platform.libraries.s3client.client.QS3Client;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.ComponentScan;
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
@ComponentScan("com.qualys.nac")
public class CephRepository {

    @Autowired
    private LoggingService loggingService;

    private Logger logger;

    @Autowired
    private CephRetryConfiguration retryConfiguration;

    @Autowired(required = false)
    @Qualifier("nacS3Client")
    private QS3Client nacS3Client;

    @PostConstruct
    void init() {
        logger = loggingService.getLogger(this.getClass());
    }

    public void createBucket(String bucketName) {
        nacS3Client.createBucket(CreateBucketRequest.builder()
                .bucket(bucketName)
                .build());
        logger.info("New bucket {} got created", bucketName);
    }
    public boolean checkBucketExists(String bucketName) {
        try {
            nacS3Client.getBucketAcl(GetBucketAclRequest.builder().bucket(bucketName).build());
            return true;
        } catch (Exception e) {
            logger.info("Bucket : {} doesn't exist in ceph", bucketName);
            return false;
        }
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
            nacS3Client.headBucket(headBucketRequest).sdkHttpResponse().statusCode();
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
            nacS3Client.createBucket(createBucketRequest);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteBucket(String bucketName) {

        //TODO revisit this method for batch delete
        ListObjectsResponse objects = nacS3Client.listObjects(ListObjectsRequest.builder().bucket(bucketName).build());
        do {
            for (S3Object objectSummary : objects.contents()) {

                String key = objectSummary.key();
                nacS3Client.deleteObject(DeleteObjectRequest.builder().bucket(bucketName).key(key).build());
                logger.info("Object : {} inside the bucket : {} has been deleted", key, bucketName);

            }
        } while (objects.isTruncated());
        nacS3Client.deleteBucket(DeleteBucketRequest.builder().bucket(bucketName).build());
        logger.info("Bucket : {} has been deleted", bucketName);
    }

    public InputStream fetchData(String bucketName, String fileName) {

        if (StringUtils.isEmpty(bucketName) || StringUtils.isEmpty(fileName))
            return null;

        ResponseBytes<GetObjectResponse> responseInputStream = nacS3Client.getObjectAsBytes(GetObjectRequest.builder().bucket(bucketName).key(fileName).build());
        return responseInputStream.asInputStream();
    }

    public URL generateUrlRequest(String bucketName, String fileName) {

        if (StringUtils.isEmpty(bucketName)) {
            logger.info("Bucket name is null or empty.");
        }
        if (StringUtils.isEmpty(fileName)) {
            logger.info("File name is null or empty in the given request for the bucket [{}]", bucketName);
        }
        URL url = nacS3Client.utilities().getUrl(GetUrlRequest.builder().bucket(bucketName).key(fileName).endpoint(URI.create(nacS3Client.getS3ClientProperties().getEndpoint())).build());
        logger.info("Download URL: {} has been generated for the file: {} in the bucket: {}", url, fileName, bucketName);
        return url;
    }

    public byte[] uploadData(String bucketName, String filePath, InputStream inputStream) throws IOException {

        if (StringUtils.isEmpty(bucketName) || StringUtils.isEmpty(filePath) || null == inputStream || inputStream.available() == 0)
            return null;
        byte[] bytes = IOUtils.toByteArray(inputStream);
        try {

            retryConfiguration.retryCephTemplate().execute(retryContext -> {

                PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                        .bucket(bucketName)
                        .key(filePath)
                        .acl(ObjectCannedACL.PUBLIC_READ)
                        .build();
                nacS3Client.putObject(putObjectRequest, RequestBody.fromBytes(bytes));
                logger.info("File has been saved at path: {} in the bucket: {}", filePath, bucketName);
                return bytes;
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
        return bytes;
    }
}
