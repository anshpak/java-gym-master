package ru.yandex.practicum.gym;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.*;

public class TimetableTest {

    private final List<Coach> coaches = Arrays.asList(
            new Coach("Васильев", "Николай", "Сергеевич"),
            new Coach("Громов", "Степан", "Никитович"),
            new Coach("Ковальчук", "Федор", "Евгеньевич"),
            new Coach("Соколовский", "Артём", "Юрьевич"),
            new Coach("Волкова", "Вероника", "Александровна"),
            new Coach("Зимина", "Алёна", "Александровна"),
            new Coach("Беляева", "Светлана", "Фёдоровна"),
            new Coach("Ветрова", "Алиса", "Сергеевна"));
    private final List<Group> groups = Arrays.asList(
            new Group("Акробатика для детей", Age.CHILD, 60),
            new Group("Акробатика для взрослых", Age.ADULT, 90)
    );
    private final DayOfWeek[] days = DayOfWeek.values();
    private final Random random = new Random();
    private final int firstAvailableForSessionHour = 10;
    private final int lastAvailableForSessionHour = 20;

    @Test
    void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        // За понедельник вернулось одно занятие.
        assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).size());
        assertEquals(singleTrainingSession, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY)
                .get(singleTrainingSession.getTimeOfDay()).getFirst());

        // За вторник не вернулось занятий.
        assertTrue(timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY).isEmpty());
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

        // За понедельник вернулось одно занятие.
        assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).size());

        // За четверг вернулось два занятия в правильном порядке: сначала в 13:00, потом в 20:00.
        Map<TimeOfDay, List<TrainingSession>> trainingSessionsForThursday =
                timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY);
        assertEquals(2, trainingSessionsForThursday.size());
        Iterator<Map.Entry<TimeOfDay, List<TrainingSession>>> iterator =
                trainingSessionsForThursday.entrySet().iterator();
        assertEquals(thursdayChildTrainingSession.getTimeOfDay(), iterator.next().getKey());
        assertEquals(thursdayAdultTrainingSession.getTimeOfDay(), iterator.next().getKey());


        // За вторник не вернулось занятий.
        assertTrue(timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY).isEmpty());

    }

    @Test
    void testGetTrainingSessionsForDayAndTime() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        // За понедельник в 13:00 вернулось одно занятие.
        assertFalse(timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY,
                singleTrainingSession.getTimeOfDay()).isEmpty());
        assertEquals(singleTrainingSession, timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY,
                singleTrainingSession.getTimeOfDay()).getFirst());

        // За понедельник в 14:00 не вернулось занятий.
        assertTrue(timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY,
                new TimeOfDay(14, 0)).isEmpty());
    }

    @Test
    void testGetTrainingSessionsForDayAndTimeWithCollisions() {
        Timetable timetable = new Timetable();

        Group childGroup = new Group("Акробатика для детей", Age.CHILD, 60);
        Group adultGroup = new Group("Акробатика для взрослых", Age.ADULT, 90);
        Coach coachNikolay = new Coach("Васильев", "Николай", "Сергеевич");
        Coach coachAlisa = new Coach("Ветрова", "Алиса", "Сергеевна");

        TrainingSession firstTrainingSession = new TrainingSession(childGroup, coachNikolay,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession secondTrainingSession = new TrainingSession(adultGroup, coachAlisa,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(firstTrainingSession);
        timetable.addNewTrainingSession(secondTrainingSession);

        // Размер timetable за понедельник равен единице.
        assertEquals(timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).size(), 1);

        // Размер списка за понедельник в 13:00 равен единице.
        assertEquals(timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY,
                        new TimeOfDay(13, 0)).size(), 2);

        assertTrue(timetable.getCountByCoaches().contains(new CounterOfTrainings(coachAlisa, 1))
                && timetable.getCountByCoaches().contains(new CounterOfTrainings(coachNikolay, 1)));
    }

    @Test
    void testGetTrainingSessionsForDayMultipleSessionsWithinHour() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        TrainingSession secondMondayChildTrainingSession = new TrainingSession(groupAdult, coach,
                DayOfWeek.MONDAY, new TimeOfDay(12, 15));

        timetable.addNewTrainingSession(secondMondayChildTrainingSession);

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        TrainingSession firstMondayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new TimeOfDay(12, 0));

        timetable.addNewTrainingSession(firstMondayChildTrainingSession);

        // За понедельник вернулось два занятия.
        Map<TimeOfDay, List<TrainingSession>> trainingSessionsForMonday =
                timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        assertEquals(2, trainingSessionsForMonday.size());

        // За понедельник вернулось два занятия в правильном порядке: сначала в 12:00, потом в 12:15.
        Iterator<Map.Entry<TimeOfDay, List<TrainingSession>>> iterator =
                trainingSessionsForMonday.entrySet().iterator();
        assertEquals(firstMondayChildTrainingSession.getTimeOfDay(), iterator.next().getKey());
        assertEquals(secondMondayChildTrainingSession.getTimeOfDay(), iterator.next().getKey());


        // За вторник не вернулось занятий.
        assertTrue(timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY).isEmpty());

    }

    @Test
    void testGetTrainingSessionsForEmptyTimetable() {
        Timetable timetable = new Timetable();

        assertTrue(timetable.getTrainingSessionsForDay(days[random.nextInt(days.length)]).isEmpty());
        assertTrue(timetable.getTrainingSessionsForDayAndTime(days[random.nextInt(days.length)],
                new TimeOfDay(random.nextInt(firstAvailableForSessionHour, lastAvailableForSessionHour),
                        random.nextInt(60))).isEmpty());
    }

    @Test
    void testGetCountByCoachesForEmptyTimetable() {
        Timetable timetable = new Timetable();
        assertTrue(timetable.getCountByCoaches().isEmpty());
        assertTrue(timetable.getTrainingsTableCounter().isEmpty());
    }

    @Test
    void testGetTrainingsTableCounterForMultipleSessionsWithRandom() {
        Timetable timetable = new Timetable();
        Map<Coach, Integer> trainingsTableCounter = new HashMap<>();

        int trainingsForWeek = 20;

        while(trainingsForWeek != 0) {
            Coach randomCoach = coaches.get(random.nextInt(coaches.size()));
            Group randomGroup = groups.get(random.nextInt(groups.size()));
            timetable.addNewTrainingSession(new TrainingSession(randomGroup, randomCoach,
                    days[random.nextInt(days.length)], new TimeOfDay(random.nextInt(firstAvailableForSessionHour,
                    lastAvailableForSessionHour),
                    random.nextInt(60))));
            trainingsTableCounter.merge(randomCoach, 1, Integer::sum);
            trainingsForWeek--;
        }

        Map<Coach, Integer> trainingsTableCounterFromTimetable = timetable.getTrainingsTableCounter();

        for (Coach coach : trainingsTableCounterFromTimetable.keySet()) {
            assertEquals(trainingsTableCounter.get(coach), trainingsTableCounterFromTimetable.get(coach));
        }
    }

    @Test
    void testGetCountByCoachesForMultipleSessionsWithRandom() {
        Timetable timetable = new Timetable();
        List<CounterOfTrainings> counterOfTrainingsList = new ArrayList<>();

        int trainingsForWeek = 20;

        while(trainingsForWeek != 0) {
            Coach randomCoach = coaches.get(random.nextInt(coaches.size()));
            Group randomGroup = groups.get(random.nextInt(groups.size()));
            timetable.addNewTrainingSession(new TrainingSession(randomGroup, randomCoach,
                    days[random.nextInt(days.length)], new TimeOfDay(random.nextInt(firstAvailableForSessionHour,
                    lastAvailableForSessionHour),
                    random.nextInt(60))));
            trainingsForWeek--;
        }

        for (Map.Entry<Coach, Integer> entry : timetable.getTrainingsTableCounter().entrySet()) {
            counterOfTrainingsList.add(new CounterOfTrainings(entry.getKey(), entry.getValue()));
        }

        Collections.sort(counterOfTrainingsList);

        assertEquals(timetable.getCountByCoaches(), counterOfTrainingsList);
    }

    @Test
    void testGetCountByCoachesForMultipleSessionsWithDeterministic() {
        Timetable timetable = new Timetable();
        List<CounterOfTrainings> counterOfTrainingsList = new ArrayList<>();
        Coach coachVasiliev = new Coach("Васильев", "Николай", "Сергеевич");
        Coach coachGromov = new Coach("Громов", "Степан", "Никитович");
        Coach coachCovalchuk = new Coach("Ковальчук", "Федор", "Евгеньевич");
        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);

        counterOfTrainingsList.add(new CounterOfTrainings(coachVasiliev, 3));
        counterOfTrainingsList.add(new CounterOfTrainings(coachGromov, 2));
        counterOfTrainingsList.add(new CounterOfTrainings(coachCovalchuk, 1));

        timetable.addNewTrainingSession(new TrainingSession(groupChild, coachVasiliev, DayOfWeek.MONDAY,
                new TimeOfDay(12, 0)));
        timetable.addNewTrainingSession(new TrainingSession(groupChild, coachVasiliev, DayOfWeek.MONDAY,
                new TimeOfDay(13, 0)));
        timetable.addNewTrainingSession(new TrainingSession(groupChild, coachVasiliev, DayOfWeek.MONDAY,
                new TimeOfDay(14, 0)));

        timetable.addNewTrainingSession(new TrainingSession(groupChild, coachGromov, DayOfWeek.MONDAY,
                new TimeOfDay(15, 0)));
        timetable.addNewTrainingSession(new TrainingSession(groupChild, coachGromov, DayOfWeek.MONDAY,
                new TimeOfDay(16, 0)));

        timetable.addNewTrainingSession(new TrainingSession(groupChild, coachCovalchuk, DayOfWeek.MONDAY,
                new TimeOfDay(17, 0)));

        assertEquals(timetable.getCountByCoaches(), counterOfTrainingsList);
    }

    @Test
    void testGetCountByCoachesForCoachesWithTheSameCredentials() {
        Timetable timetable = new Timetable();
        List<CounterOfTrainings> counterOfTrainingsList = new ArrayList<>();
        Coach coachVasiliev1 = new Coach("Васильев", "Николай", "Сергеевич");
        Coach coachVasiliev2 = new Coach("Васильев", "Николай", "Сергеевич");
        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);

        counterOfTrainingsList.add(new CounterOfTrainings(new Coach("Васильев", "Николай", "Сергеевич"), 2));

        timetable.addNewTrainingSession(new TrainingSession(groupChild, coachVasiliev1, DayOfWeek.MONDAY,
                new TimeOfDay(12, 0)));
        timetable.addNewTrainingSession(new TrainingSession(groupChild, coachVasiliev2, DayOfWeek.MONDAY,
                new TimeOfDay(13, 0)));

        assertEquals(timetable.getCountByCoaches(), counterOfTrainingsList);
    }

}
