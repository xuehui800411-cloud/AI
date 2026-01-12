package demo;

import demo.agent.SimpleAgent;
import demo.llm.LlmClient;
import demo.tool.CalculatorTool;
import org.springframework.ai.chat.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AgentDemoApplication implements ApplicationRunner {

    @Autowired
    private ChatClient chatClient;

    public static void main(String[] args) {
        SpringApplication.run(AgentDemoApplication.class, args);
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        SimpleAgent agent = new SimpleAgent(
                new LlmClient(chatClient),
                new CalculatorTool()
        );

        System.out.println(agent.run("计算 (1200 * 1.08) / 3"));
    }
}