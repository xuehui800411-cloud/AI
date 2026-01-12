package demo.agent;

import demo.llm.LlmClient;
import demo.tool.CalculatorTool;

public class SimpleAgent {

    private final LlmClient llm;
    private final CalculatorTool calculator;

    public SimpleAgent(LlmClient llm, CalculatorTool calculator) {
        this.llm = llm;
        this.calculator = calculator;
    }

    public String run(String goal) {

        String prompt = (
                """
                You are an AI agent.
                Decide if calculation is needed.
                If yes, reply: ACTION:CALC(expression)
                Otherwise reply: FINAL:answer
                Question: %s""").formatted(goal
        );

        String response = llm.think(prompt);

        if (response.startsWith("ACTION:CALC")) {
            String expr = response.substring(response.indexOf("(") + 1, response.indexOf(")"));
            String result = calculator.calculate(expr);
            return llm.think("Calculation result is " + result + ". Answer the user.");
        }

        return response.replace("FINAL:", "");
    }
}