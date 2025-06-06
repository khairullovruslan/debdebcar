package ru.itis.khairullovruslan.config.property;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "minio-object-storage")
public class MinioObjectStorageProperties {
    private String endpoint;
    private String publicUrl;
    private String accessKey;
    private String accessSecret;
    private String bucket;
}
