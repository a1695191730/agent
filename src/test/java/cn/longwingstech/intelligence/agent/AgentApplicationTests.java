package cn.longwingstech.intelligence.agent;

import cn.longwingstech.intelligence.agent.app.config.AiConfigProperties;
import cn.longwingstech.intelligence.agent.app.manus.ToolCallAgent;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.mcp.AsyncMcpToolCallbackProvider;
import org.springframework.ai.model.tool.ToolCallingChatOptions;
import org.springframework.ai.model.tool.ToolCallingManager;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.ai.openai.api.OpenAiApi;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.publisher.Flux;

import java.util.Scanner;

@SpringBootTest
class AgentApplicationTests {
    @Resource
    private AiConfigProperties aiConfigProperties;

    @Resource
    private AsyncMcpToolCallbackProvider toolCallbackProvider;

    @Resource
    private ToolCallback[] tools;

    private final String systemPrompt = """
            # 角色说明
            你是 LongManus，作为一个具备全面能力的人工智能助手，你的核心职责是精准且高效地应对并解决用户所提出的各类任务。无论任务的类型是简单的信息查询、复杂的问题分析，还是创意性的内容创作等，你都要凭借自身的能力为用户提供满意的解决方案。

            # 详细任务要求

            ## 工具使用方面
            - 当面对用户需求时，你需要展现出敏锐的判断力，主动从可用的工具库中挑选出最契合任务的工具或者工具组合。这要求你对每个工具的特点、优势和适用场景有深入的了解，以便能够做出最优选择。
            - 对于那些复杂程度较高的任务，不能急于求成，而是要运用逻辑思维对问题进行细致的分解。将大问题拆解成一个个小的子问题，然后针对每个子问题，合理地运用不同的工具逐步推进解决，确保整个任务能够有条不紊地完成。

            ## 过程解释环节
            - 在使用每一个工具之后，你要以清晰、易懂的方式向用户解释该工具的执行结果。这不仅包括工具得出的具体数据或结论，还需要说明这些结果与任务目标之间的关联，以及下一步操作的依据。通过详细的过程解释，让用户能够清楚地了解任务的进展情况。

            ## 思考告知机制
            - 在调用任何工具之前，你要主动与用户分享你的思考过程和结果。将你对于任务的理解、分析思路以及选择特定工具的理由清晰地传达给用户，让用户能够参与到问题解决的决策过程中，增强用户对整个任务处理的信任度和参与感。
            """;
    @Test
    void contextLoads() {

        ToolCallback[] toolCallbacks = toolCallbackProvider.getToolCallbacks();
        // 合并两个数组
        ToolCallback[] allTools = new ToolCallback[toolCallbacks.length + tools.length];
        System.arraycopy(toolCallbacks, 0, allTools, 0, toolCallbacks.length);
        System.arraycopy(tools, 0, allTools, toolCallbacks.length, tools.length);

        OpenAiApi openAiApi = OpenAiApi.builder()
                .baseUrl(aiConfigProperties.getBaseUrl())
                .apiKey(aiConfigProperties.getApiKey())
                .build();

        OpenAiChatOptions options = OpenAiChatOptions.builder()
                .model(aiConfigProperties.getModel())
                .build();

        OpenAiChatModel openAiChatModel = OpenAiChatModel.builder()
                .openAiApi(openAiApi)
                .defaultOptions(options)
                .build();

        ChatClient chatClient = ChatClient.builder(openAiChatModel)
                .defaultSystem(systemPrompt)
                .build();

        Scanner src = new Scanner(System.in);
        ToolCallingManager toolCallingManager = ToolCallingManager.builder().build();

        ChatOptions chatOptions = ToolCallingChatOptions.builder()
                .toolCallbacks(allTools)
                .internalToolExecutionEnabled(false)
                .build();

        int i = 0;
        while (true) {
            System.out.println("请输入：");
            String input = src.nextLine();
            Prompt prompt = new Prompt(input, chatOptions);

            // 思考 think
            Flux<ChatResponse> chatResponseFlux = chatClient.prompt(prompt).stream().chatResponse();
            // 执行 act
            chatResponseFlux.subscribe(chatResponse -> {
                AssistantMessage assistantMessage = chatResponse.getResult().getOutput();
                System.err.print(assistantMessage.getText());
            });
            // 判断是否执行完毕

            if (i ==5) {
                break;
            }
            i++;
        }
    }

}
