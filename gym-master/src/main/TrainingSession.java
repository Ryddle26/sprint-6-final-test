package main;

public class TrainingSession implements Comparable<TrainingSession> {
    //группа
    private Group group;
    //тренер
    private Coach coach;
    //день недели
    private DayOfWeek dayOfWeek;
    //время начала занятия
    private TimeOfDay timeOfDay;

    public TrainingSession(Group group, Coach coach, DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        this.group = group;
        this.coach = coach;
        this.dayOfWeek = dayOfWeek;
        this.timeOfDay = timeOfDay;
    }

    public Group getGroup() {
        return group;
    }

    public Coach getCoach() {
        return coach;
    }

    public DayOfWeek getDayOfWeek() {
        return dayOfWeek;
    }

    public TimeOfDay getTimeOfDay() {
        return timeOfDay;
    }

    @Override
    public int compareTo(TrainingSession o) {

        int hoursComparison = Integer.compare(this.timeOfDay.getHours(), o.timeOfDay.getHours());

        if (hoursComparison != 0) {
            return hoursComparison;
        } else {
            return Integer.compare(this.timeOfDay.getMinutes(), o.timeOfDay.getMinutes());
        }

    }
}
