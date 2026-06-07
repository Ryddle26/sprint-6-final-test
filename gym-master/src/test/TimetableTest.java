package test;
import main.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class TimetableTest {

    @Test
    void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
            DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        //Проверить, что за понедельник вернулось одно занятие
        List<TrainingSession> mondaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        assertEquals(1, mondaySessions.size());

        //Проверить, что за вторник не вернулось занятий
        List<TrainingSession> tuesdaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);
        assertEquals(0, tuesdaySessions.size());
    }

    @Test
    void testGetTrainingSessionsForDayMultipleSessions() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));

        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        TrainingSession mondayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession thursdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        TrainingSession saturdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.SATURDAY, new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(mondayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);
        timetable.addNewTrainingSession(saturdayChildTrainingSession);

        // Проверить, что за понедельник вернулось одно занятие
        List<TrainingSession> mondaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        assertEquals(1, mondaySessions.size());

        // Проверить, что за четверг вернулось два занятия в правильном порядке: сначала в 13:00, потом в 20:00
        List<TrainingSession> thursdaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY);
        assertEquals(2, thursdaySessions.size());

        List<TrainingSession> thursdaySession13 = timetable.getTrainingSessionsForDayAndTime(
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0)
        );
        List<TrainingSession> thursdaySession20 = timetable.getTrainingSessionsForDayAndTime(
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0)
        );

        assertNotNull(thursdaySession13, "Занятие в четверг в 13:00 не найдено");
        assertNotNull(thursdaySession20, "Занятие в четверг в 20:00 не найдено");

        // Проверить, что за вторник не вернулось занятий
        List<TrainingSession> tuesdaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);
        assertEquals(0, tuesdaySessions.size());
    }

    @Test
    void testGetTrainingSessionsForDayAndTime() {
        Timetable timetable = new Timetable();

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        Coach coachA = new Coach("Васильев", "Николай", "Сергеевич");
        Coach coachB = new Coach("Сидоров", "Пётр", "Николаевич");

        TrainingSession firstTrainingSession = new TrainingSession(groupChild, coachA,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession secondTrainingSession = new TrainingSession(groupAdult, coachB,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(firstTrainingSession);
        timetable.addNewTrainingSession(secondTrainingSession);

        List<TrainingSession> mondaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        assertEquals(2, mondaySessions.size());


        List<TrainingSession> sessionsAt13 = timetable.getTrainingSessionsForDayAndTime(
                DayOfWeek.MONDAY,
                new TimeOfDay(13, 0)
        );
        assertEquals(2, sessionsAt13.size());
        assertTrue(sessionsAt13.contains(firstTrainingSession));
        assertTrue(sessionsAt13.contains(secondTrainingSession));

        List<TrainingSession> sessionAt14 = timetable.getTrainingSessionsForDayAndTime(
                DayOfWeek.MONDAY,
                new TimeOfDay(14, 0)
        );
        assertEquals(0, sessionAt14.size(), "Не должно быть занятий в понедельник в 14:00");
        assertNotSame(null, sessionAt14);
    }

    @Test
    void testOneCoachMultipleTrainings() {
        // Arrange: создаём расписание и добавляем 3 тренировки одного тренера
        Timetable timetable = new Timetable();
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        Group group = new Group("Акробатика для детей", Age.CHILD, 60);

        timetable.addNewTrainingSession(new TrainingSession(
                group, coach, DayOfWeek.MONDAY, new TimeOfDay(9, 0)));
        timetable.addNewTrainingSession(new TrainingSession(
                group, coach, DayOfWeek.TUESDAY, new TimeOfDay(10, 0)));
        timetable.addNewTrainingSession(new TrainingSession(
                group, coach, DayOfWeek.WEDNESDAY, new TimeOfDay(11, 0)));


        List<CounterOfTrainings> result = timetable.getCountByCoaches();

        assertEquals(1, result.size(), "Должен быть один тренер в результате");
        CounterOfTrainings counter = result.get(0);
        assertEquals("Васильев", counter.getCoach().getSurname());
        assertEquals("Николай", counter.getCoach().getName());
        assertEquals("Сергеевич", counter.getCoach().getMiddleName());
        assertEquals(3, counter.getTrainingCount(), "Тренер должен вести 3 тренировки");
    }

    @Test
    void testMultipleCoachesWithDifferentTrainingCounts() {
        // Arrange: создаём расписание с тренерами, у которых разное число тренировок
        Timetable timetable = new Timetable();

        Coach coachA = new Coach("Васильев", "Николай", "Сергеевич"); // 3 тренировки
        Coach coachB = new Coach("Сидоров", "Пётр", "Николаевич"); // 2 тренировки
        Coach coachC = new Coach("Козлова", "Мария", "Геннадьевна"); // 1 тренировка

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);

       timetable.addNewTrainingSession(new TrainingSession(
               groupChild, coachA, DayOfWeek.MONDAY, new TimeOfDay(9, 0)));
       timetable.addNewTrainingSession(new TrainingSession(
               groupChild, coachA, DayOfWeek.TUESDAY, new TimeOfDay(10, 0)));
       timetable.addNewTrainingSession(new TrainingSession(
               groupAdult, coachA, DayOfWeek.WEDNESDAY, new TimeOfDay(11, 0)));

       timetable.addNewTrainingSession(new TrainingSession(
               groupChild, coachB, DayOfWeek.FRIDAY, new TimeOfDay(10, 0)));
       timetable.addNewTrainingSession(new TrainingSession(
               groupAdult, coachB, DayOfWeek.SUNDAY, new TimeOfDay(11, 0)));

       timetable.addNewTrainingSession(new TrainingSession(
               groupChild, coachC, DayOfWeek.THURSDAY, new TimeOfDay(10, 0)));


       List<CounterOfTrainings> result = timetable.getCountByCoaches();

       assertEquals(3, result.size(), "Должно быть 3 тренера в результате");

       CounterOfTrainings first = result.get(0); // Первый — с наибольшим числом тренировок
       assertEquals("Васильев", first.getCoach().getSurname());
       assertEquals("Николай", first.getCoach().getName());
       assertEquals("Сергеевич", first.getCoach().getMiddleName());
       assertEquals(3, first.getTrainingCount());

       CounterOfTrainings second = result.get(1); // Второй — 2 тренировки
       assertEquals("Сидоров", second.getCoach().getSurname());
       assertEquals("Пётр", second.getCoach().getName());
       assertEquals("Николаевич", second.getCoach().getMiddleName());
       assertEquals(2, second.getTrainingCount());

       CounterOfTrainings third = result.get(2); // Третий — 1 тренировка
       assertEquals("Козлова", third.getCoach().getSurname());
       assertEquals("Мария", third.getCoach().getName());
       assertEquals("Геннадьевна", third.getCoach().getMiddleName());
       assertEquals(1, third.getTrainingCount());
    }

    @Test
    void testEmptyTimetable() {
        Timetable timetable = new Timetable();

        List<CounterOfTrainings> result = timetable.getCountByCoaches();

        assertTrue(result.isEmpty(), "Список должен быть пустым, если нет тренировок");
    }

}
