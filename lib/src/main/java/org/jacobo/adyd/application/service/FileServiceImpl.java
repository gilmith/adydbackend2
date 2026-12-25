package org.jacobo.adyd.application.service;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.jacobo.adyd.domain.exception.AdydException;
import org.jacobo.adyd.domain.exception.AdydFileException;
import org.jacobo.adyd.domain.model.FileStoreModel;
import org.jacobo.adyd.domain.model.filestore.BucketEnum;
import org.jacobo.adyd.domain.repository.FileStoreRepository;
import org.jacobo.adyd.domain.service.FileService;
import org.jacobo.adyd.domain.service.infra.BucketStore;
import org.jacobo.adyd.domain.service.infra.ObjectStore;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class FileServiceImpl implements FileService {

    private final FileStoreRepository fileStoreRepository;
    private final BucketStore bucketStore;
    private final ObjectStore objectStore;


    @Override
    public Boolean existsFileInStorage(String fileName, BucketEnum bucket) {
        return objectStore.exists(fileName, bucket);
    }

    @Override
    public FileStoreModel uploadAndGenerateUrl(String fileName, BucketEnum bucket, InputStream stream) {
        return fileStoreRepository.findByFileName(fileName)
                .map(fileStoreModel ->
                    updateFileStoreModel(fileStoreModel, bucket, fileName, stream)
                ).orElseGet(() -> createNewFileStoreModel(fileName, bucket, stream));

    }

    private FileStoreModel createNewFileStoreModel(String fileName, BucketEnum bucket, InputStream stream) {
        try {
            val fileStoreModel = new FileStoreModel();
            fileStoreModel.setFileName(fileName);
            String contentType = URLConnection.guessContentTypeFromName(fileName);
            fileStoreModel.setUrl(objectStore.uploadFile(fileName, bucket, contentType,
                    stream));
            return fileStoreRepository.save(fileStoreModel);
        } catch (AdydFileException e) {
            log.error(e.getDetailedMessage());
            throw new AdydException("Error uploading campaign image");
        }
    }


    private FileStoreModel updateFileStoreModel(FileStoreModel fileStoreModel, BucketEnum bucket, String fileName, InputStream stream) {
        try (InputStream inputStream = stream) {
            if(!bucketStore.existsBucket(bucket)){
                bucketStore.createBucket(bucket);
            }
            String contentType = URLConnection.guessContentTypeFromName(fileName);
            fileStoreModel.setUrl(objectStore.uploadFile(fileName, bucket, contentType,
                    inputStream));
            return fileStoreRepository.save(fileStoreModel);
        } catch (AdydFileException e) {
            log.error(e.getDetailedMessage());
            throw new AdydException("Error uploading campaign image");
        } catch (IOException e) {
            log.error("Error uploading campaign image", e);
            throw new AdydException("Error uploading campaign image");
        }
    }

    @Override
    public FileStoreModel getFileByName(String fileName) {
        return null;
    }
}
