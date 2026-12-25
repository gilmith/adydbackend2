package org.jacobo.adyd.domain.service.infra;

import org.jacobo.adyd.domain.exception.AdydFileException;
import org.jacobo.adyd.domain.model.filestore.BucketEnum;

import java.io.InputStream;

public interface ObjectStore {

    String uploadFile(String fileName, BucketEnum bucket, String contentType, InputStream inputStream) throws AdydFileException;

    Boolean exists(String fileName, BucketEnum bucket);

}