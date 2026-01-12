package demo.tool;

public class CalculatorTool {

    public String calculate(String input) {
        try {
            return String.valueOf(eval(input));
        } catch (Exception e) {
            return "ERROR";
        }
    }

    private double eval(String expr) throws Exception {
        return ((Number) new javax.script.ScriptEngineManager()
                .getEngineByName("JavaScript")
                .eval(expr)).doubleValue();
    }
}