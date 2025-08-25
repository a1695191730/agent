package cn.longwingstech.intelligence.agent.langchain4j;

import dev.langchain4j.model.chat.StreamingChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.openai.OpenAiStreamingChatModel;
import jakarta.annotation.Resource;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import java.time.Duration;
import java.util.List;

@Data
@Configuration
@ConfigurationProperties("langchain4j.prototype-streaming-chat-model")
public class PrototypeStreamingChatModelConfig {
    private String apiKey;
    private String baseUrl;
    private String modelName;
    private Boolean logRequests;
    private Boolean logResponses;
    private Integer maxTokens;
    private Double temperature;
    private Integer maxRetries;

    @Resource
    private SuperAgentChatModelListener superAgentChatModelListener;
    @Bean("prototypeStreamingChatModel")
    @Scope("prototype")
    public StreamingChatModel prototypeStreamingChatModel() {
        return OpenAiStreamingChatModel.builder()
                .apiKey(apiKey)
                .baseUrl(baseUrl)
                .modelName(modelName)
                .logRequests(logRequests)
                .logResponses(logResponses)
                .maxTokens(maxTokens)
                .temperature(temperature)
                .listeners(List.of(superAgentChatModelListener))
                .timeout(Duration.ofMinutes(15))
                .build();
    }
}
