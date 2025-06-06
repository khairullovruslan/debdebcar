package ru.itis.khairullovruslan.service.impl;

import io.minio.GetPresignedObjectUrlArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import io.minio.http.Method;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ru.itis.khairullovruslan.config.property.MinioObjectStorageProperties;
import ru.itis.khairullovruslan.service.MinioService;

import java.io.InputStream;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MinioServiceImpl implements MinioService {
    private static final Logger log = LoggerFactory.getLogger(MinioServiceImpl.class);

    private final MinioClient minioClient;
    private final MinioObjectStorageProperties properties;

    public String uploadFile(MultipartFile file) {
        String fileName = UUID.randomUUID() + "-" + file.getOriginalFilename();
        log.info("Начало загрузки файла: {} в MinIO", fileName);

        try (InputStream inputStream = file.getInputStream()) {
            minioClient.putObject(
                    PutObjectArgs.builder()
                            .bucket(properties.getBucket())
                            .object(fileName)
                            .stream(inputStream, file.getSize(), -1)
                            .contentType(file.getContentType())
                            .build()
            );
            log.info("Файл {} успешно загружен в MinIO", fileName);
            return fileName;
        } catch (Exception e) {
            log.error("Ошибка при загрузке файла {} в MinIO", fileName, e);
            throw new RuntimeException("Ошибка при загрузке файла в MinIO", e);
        }
    }

    public String getFileUrl(String filename) {
        log.info("Получение URL для файла: {}", filename);
        try {
            String url = minioClient.getPresignedObjectUrl(
                    GetPresignedObjectUrlArgs.builder()
                            .method(Method.GET)
                            .bucket(properties.getBucket())
                            .object(filename)
                            .build()
            );
            log.info("URL для файла {} успешно получен", filename);
            return url;
        } catch (Exception e) {
            log.error("Ошибка при получении URL для файла {}", filename, e);
            throw new RuntimeException("Ошибка при получении ссылки на файл", e);
        }
    }
}
