package ru.itis.khairullovruslan.service;

import org.springframework.web.multipart.MultipartFile;

public interface MinioService {
    String uploadFile(MultipartFile file);

    String getFileUrl(String filename);
}
