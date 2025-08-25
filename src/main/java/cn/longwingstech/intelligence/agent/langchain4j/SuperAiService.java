package cn.longwingstech.intelligence.agent.langchain4j;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.TokenStream;
import dev.langchain4j.service.UserMessage;

/**
 * langchain 4j 服务
 */
public interface SuperAiService {
    @SystemMessage("prompts/super-prompt.txt")
    TokenStream chat(@MemoryId String memoryId,@UserMessage String message);
}
