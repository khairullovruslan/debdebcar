package ru.itis.khairullovruslan.config.property;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "graph-hopper-api")
public class GraphHopperApiProperties {
    private String key;
}
