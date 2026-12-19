package org.jacobo.adyd.domain.service.infra;

import org.jacobo.adyd.domain.exception.AdydFileException;

import java.io.InputStream;

public interface ObjectStore {

    String uploadFile(String fileName, String bucket, String contentType, InputStream inputStream) throws AdydFileException;

    Boolean exists(String fileName, String bucket);
}