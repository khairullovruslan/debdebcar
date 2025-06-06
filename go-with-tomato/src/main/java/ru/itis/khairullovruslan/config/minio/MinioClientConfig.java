package ru.itis.khairullovruslan.config.minio;

import io.minio.MinioClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.itis.khairullovruslan.config.property.MinioObjectStorageProperties;

@Configuration
public class MinioClientConfig {
    @Bean
    public MinioObjectStorageProperties minioObjectStorageProperties(){
        return new MinioObjectStorageProperties();
    }
    @Bean
    public MinioClient minioClient(MinioObjectStorageProperties minioObjectStorageProperties){
        return MinioClient.builder()
                .endpoint(minioObjectStorageProperties.getEndpoint())
                .credentials(
                        minioObjectStorageProperties.getAccessKey(), minioObjectStorageProperties().getAccessSecret())
                .build();
    }
}
