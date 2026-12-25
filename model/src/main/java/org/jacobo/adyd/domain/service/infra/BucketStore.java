package org.jacobo.adyd.domain.service.infra;

import org.jacobo.adyd.domain.model.filestore.BucketEnum;

public interface BucketStore {

    Boolean existsBucket(BucketEnum bucketName);

    void createBucket(BucketEnum bucketName);
}