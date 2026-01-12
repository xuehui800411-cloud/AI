package demo.agent;

public class AgentContext {
    private String goal;
    private String observation;
    private boolean done;

    public AgentContext(String goal) {
        this.goal = goal;
    }

    public String getGoal() { return goal; }
    public String getObservation() { return observation; }
    public void setObservation(String observation) { this.observation = observation; }
    public boolean isDone() { return done; }
    public void setDone(boolean done) { this.done = done; }
}