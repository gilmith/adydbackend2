package org.jacobo.adyd.infraestructure.service;

import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.jacobo.adyd.domain.exception.AdydFileException;
import org.jacobo.adyd.domain.model.filestore.BucketEnum;
import org.jacobo.adyd.domain.service.infra.BucketStore;
import org.jacobo.adyd.domain.service.infra.ObjectStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.*;

import java.io.IOException;
import java.io.InputStream;

@Service
@Slf4j
public class FileStoreServiceImpl implements ObjectStore, BucketStore {

    private final S3Client adydS3;
    private final String fileStoreUrl;

    public FileStoreServiceImpl(S3Client adydS3, @Value("${s3.url-download}") String fileStoreUrl) {
        this.adydS3 = adydS3;
        this.fileStoreUrl = fileStoreUrl;
    }

    @Override
    public String uploadFile(String fileName, BucketEnum bucket, String contentType, InputStream inputStream) throws AdydFileException {
        val request = PutObjectRequest.builder()
                .bucket(bucket.getBucketName())
                .key(fileName)
                .contentType(contentType)
                .build();
        try {
            adydS3.putObject(request, RequestBody.fromBytes(inputStream.readAllBytes()));
        } catch (IOException | S3Exception e) {
            log.error("Upload error {}", e.getMessage());
            throw new AdydFileException(String.format("Upload error for file %s", fileName), e.getMessage());
        }

        return String.format("%s/buckets/%s/%s", fileStoreUrl, bucket, fileName);
    }

    @Override
    public Boolean exists(String fileName, BucketEnum bucket) {
        val headRequest = HeadObjectRequest.builder()
                .bucket(bucket.getBucketName())
                .key(fileName)
                .build();
        try {
            return adydS3.headObject(headRequest).sdkHttpResponse().isSuccessful();
        } catch (NoSuchKeyException e) {
            log.info("File does not exist in S3 bucket");
            return false;
        }
    }

    @Override
    public Boolean existsBucket(BucketEnum bucket) {
        val bucketRequest = HeadBucketRequest.builder().bucket(bucket.getBucketName()).build();
        try {
            return adydS3.headBucket(bucketRequest).sdkHttpResponse().isSuccessful();
        } catch (NoSuchBucketException e){
           log.info("Bucket does not exists");
            return false;
        }
    }

    @Override
    public void createBucket(BucketEnum bucket) {
        val bucketRequest = CreateBucketRequest
                .builder()
                .bucket(bucket.getBucketName())
                .build();
        try {
            adydS3.createBucket(bucketRequest).sdkHttpResponse().isSuccessful();
        } catch (BucketAlreadyExistsException e){
            log.info("bucket already exists");
        }
    }


}
