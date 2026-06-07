package main;
import java.util.*;

public class Timetable {
    private TreeMap<DayOfWeek, List<TrainingSession>> timetable;
    private Map<Pair<DayOfWeek, TimeOfDay>, List<TrainingSession>> sessionByDayAndTime;

    public Timetable() {
        this.timetable = new TreeMap<>();
        this.sessionByDayAndTime = new HashMap<>();
    }

    public void addNewTrainingSession(TrainingSession trainingSession) {
        //сохраняем занятие в расписании
        DayOfWeek dayOfWeek = trainingSession.getDayOfWeek();
        List<TrainingSession> sessionForDay = timetable.get(dayOfWeek);
        if (sessionForDay == null) {
            sessionForDay = new ArrayList<>();
            timetable.put(dayOfWeek, sessionForDay);
        }

        sessionForDay.add(trainingSession);
        Collections.sort(sessionForDay);

        Pair<DayOfWeek, TimeOfDay> key = new Pair<>(
                dayOfWeek,
                trainingSession.getTimeOfDay()
        );

        List<TrainingSession> sessionAtTime = sessionByDayAndTime.get(key);
        if (sessionAtTime == null) {
            sessionAtTime = new ArrayList<>();
            sessionByDayAndTime.put(key, sessionAtTime);
        }

        sessionAtTime.add(trainingSession);

    }

    public List<TrainingSession> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        List<TrainingSession> sessions = timetable.get(dayOfWeek);

        if (sessions != null) {
            return sessions;
        } else {
            return Collections.emptyList();
        }
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        List<TrainingSession> result = new ArrayList<>();

        for (Map.Entry<Pair<DayOfWeek, TimeOfDay>, List<TrainingSession>> entry : sessionByDayAndTime.entrySet()) {
            Pair<DayOfWeek, TimeOfDay> currentKey = entry.getKey();
            List<TrainingSession> sessions = entry.getValue();

            if (currentKey.getFirst().equals(dayOfWeek) && currentKey.getSecond().equals(timeOfDay)) {
                result.addAll(sessions);
            }
        }

        if (result != null) {
            return result;
        } else {
            return Collections.emptyList();
        }

    }

    public List<CounterOfTrainings> getCountByCoaches() {
        Map<Coach, Integer> coachTrainingCount = new HashMap<>();

        for (List<TrainingSession> sessionForDay : timetable.values()) {
            for (TrainingSession session : sessionForDay) {
                Coach coach = session.getCoach();
                if (coachTrainingCount.containsKey(coach)) {
                    coachTrainingCount.put(coach, coachTrainingCount.get(coach) + 1);
                } else {
                    coachTrainingCount.put(coach, 1);
                }
            }
        }

        List<CounterOfTrainings> counters = new ArrayList<>();
        for (Map.Entry<Coach, Integer> entry : coachTrainingCount.entrySet()) {
            counters.add(new CounterOfTrainings(entry.getKey(), entry.getValue()));
        }

        counters.sort(Comparator.comparing(CounterOfTrainings::getTrainingCount).reversed());

        return counters;

    }


}

