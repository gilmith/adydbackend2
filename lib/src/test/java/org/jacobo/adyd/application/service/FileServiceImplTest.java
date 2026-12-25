package org.jacobo.adyd.application.service;

import org.jacobo.adyd.domain.exception.AdydException;
import org.jacobo.adyd.domain.exception.AdydFileException;
import org.jacobo.adyd.domain.model.FileStoreModel;
import org.jacobo.adyd.domain.model.filestore.BucketEnum;
import org.jacobo.adyd.domain.repository.FileStoreRepository;
import org.jacobo.adyd.domain.service.infra.ObjectStore;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FileServiceImplTest {
    @Mock
    private FileStoreRepository fileStoreRepository;
    @Mock
    private ObjectStore objectStore;
    @InjectMocks
    private FileServiceImpl fileService;

    private static FileStoreModel fileStoreModel;

    @BeforeAll
    static void setUp() {
        fileStoreModel = FileStoreModel.builder()
                .id(1L)
                .fileName("test.png")
                .url("https://test.com/test.png")
                .build();
    }

    @Test
    void existsFileInStorage_ok() {
        when(objectStore.exists("test.png", BucketEnum.CAMPAIGNS)).thenReturn(true);

        Boolean result = fileService.existsFileInStorage("test.png", BucketEnum.CAMPAIGNS);

        assertTrue(result);
        verify(objectStore).exists("test.png", BucketEnum.CAMPAIGNS);
    }

    @Test
    void existsFileInStorage_notExists() {
        when(objectStore.exists("missing.png", BucketEnum.CAMPAIGNS)).thenReturn(false);

        Boolean result = fileService.existsFileInStorage("missing.png", BucketEnum.CAMPAIGNS);

        assertFalse(result);
        verify(objectStore).exists("missing.png", BucketEnum.CAMPAIGNS);
    }

    @Test
    void uploadAndGenerateUrl_newFile() throws IOException {
        ByteArrayInputStream stream = new ByteArrayInputStream("test-content".getBytes());
        when(fileStoreRepository.findByFileName("test.png")).thenReturn(Optional.empty());
        when(objectStore.uploadFile(eq("test.png"), eq(BucketEnum.CAMPAIGNS), anyString(), any()))
                .thenReturn("https://s3.com/test.png");
        when(fileStoreRepository.save(any(FileStoreModel.class))).thenReturn(fileStoreModel);

        FileStoreModel result = fileService.uploadAndGenerateUrl("test.png", BucketEnum.CAMPAIGNS, stream);

        assertNotNull(result);
        assertTrue(result.getFileName().contains("test"));
        verify(objectStore).uploadFile(eq("test.png"), eq(BucketEnum.CAMPAIGNS), anyString(), any());
        verify(fileStoreRepository).save(any(FileStoreModel.class));
    }

    @Test
    void uploadAndGenerateUrl_existingFile() throws IOException {
        ByteArrayInputStream stream = new ByteArrayInputStream("updated-content".getBytes());
        FileStoreModel existing = FileStoreModel.builder()
                .id(1L)
                .fileName("test.png")
                .url("https://old.com/test.png")
                .build();

        when(fileStoreRepository.findByFileName("test.png")).thenReturn(Optional.of(existing));
        when(objectStore.uploadFile(eq("test.png"), eq(BucketEnum.CAMPAIGNS), anyString(), any()))
                .thenReturn("https://s3.com/test.png");
        when(fileStoreRepository.save(any(FileStoreModel.class))).thenReturn(existing);

        FileStoreModel result = fileService.uploadAndGenerateUrl("test.png", BucketEnum.CAMPAIGNS, stream);

        assertNotNull(result);
        assertTrue(result.getUrl().contains("s3.com"));
        verify(objectStore).uploadFile(eq("test.png"), eq(BucketEnum.CAMPAIGNS), anyString(), any());
        verify(fileStoreRepository).save(existing);
    }

    @Test
    void uploadAndGenerateUrl_uploadFails() {
        ByteArrayInputStream stream = new ByteArrayInputStream("test-content".getBytes());
        when(fileStoreRepository.findByFileName("test.png")).thenReturn(Optional.empty());
        when(objectStore.uploadFile(anyString(), any(BucketEnum.class), anyString(), any()))
                .thenThrow(new AdydFileException("Upload failed", "upload failed"));

        AdydException exception = assertThrows(AdydException.class,
                () -> fileService.uploadAndGenerateUrl("test.png", BucketEnum.CAMPAIGNS, stream));

        assertTrue(exception.getMessage().contains("Error uploading campaign image"));
        verify(fileStoreRepository, never()).save(any());
    }

    @Test
    void getFileByName_notFound() {
        FileStoreModel result = fileService.getFileByName("missing.png");

        assertNull(result);
    }
}
