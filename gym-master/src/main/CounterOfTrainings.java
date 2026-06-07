package main;

public class CounterOfTrainings {
    private final Coach coach;
    private final int trainingCount;

    public CounterOfTrainings(Coach coach, int trainingCount) {
        this.coach = coach;
        this.trainingCount = trainingCount;
    }

    public Coach getCoach() {
        return coach;
    }

    public int getTrainingCount() {
        return trainingCount;
    }
}
