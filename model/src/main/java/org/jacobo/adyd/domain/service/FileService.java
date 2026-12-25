package org.jacobo.adyd.domain.service;

import org.jacobo.adyd.domain.model.FileStoreModel;
import org.jacobo.adyd.domain.model.filestore.BucketEnum;

import java.io.InputStream;

public interface FileService {

    Boolean existsFileInStorage(String fileName, BucketEnum bucket);
    FileStoreModel uploadAndGenerateUrl(String fileName, BucketEnum bucket, InputStream stream);
    FileStoreModel getFileByName(String fileName);
}
