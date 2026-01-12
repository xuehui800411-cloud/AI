package demo.llm;

import org.springframework.ai.chat.ChatClient;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;

public class LlmClient {

    private final ChatClient chatClient;

    public LlmClient(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public String think(String prompt) {
        UserMessage userMessage = new UserMessage(prompt);
        Prompt p = new Prompt(userMessage);
        return chatClient.call(p).getResult().getOutput().getContent();
    }
}