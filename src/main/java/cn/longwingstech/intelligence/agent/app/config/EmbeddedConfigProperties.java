package cn.longwingstech.intelligence.agent.app.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "spring.embedded")
@Data
public class EmbeddedConfigProperties {
    private String apiKey;
    private String baseUrl;
    private String model;
}
