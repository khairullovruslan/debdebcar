package ru.itis.khairullovruslan.config.minio;

import io.minio.MinioClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.itis.khairullovruslan.config.property.MinioObjectStorageProperties;

@Configuration
@EnableConfigurationProperties(MinioObjectStorageProperties.class)
public class MinioClientConfig {
    private static final Logger log = LoggerFactory.getLogger(MinioClientConfig.class);

    @Bean
    public MinioClient minioClient(MinioObjectStorageProperties properties) {
        log.info("Configuring MinIO client with endpoint: {}", properties.getEndpoint());
        log.info("Using access key: {}", properties.getAccessKey());
        log.info("Using bucket: {}", properties.getBucket());
        
        return MinioClient.builder()
                .endpoint(properties.getEndpoint())
                .credentials(properties.getAccessKey(), properties.getAccessSecret())
                .build();
    }
}
