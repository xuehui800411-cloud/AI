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

        String prompt = String.format(
            "You are an AI agent.\n" +
            "Decide if calculation is needed.\n" +
            "If yes, reply: ACTION:CALC(expression)\n" +
            "Otherwise reply: FINAL:answer\n" +
            "Question: %s", goal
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