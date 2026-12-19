package org.jacobo.adyd.domain.service.infra;

public interface BucketStore {

    Boolean existsBucket(String bucketName);

    void createBucket(String bucketName);
}