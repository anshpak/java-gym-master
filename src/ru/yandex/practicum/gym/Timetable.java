package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private final Map<DayOfWeek, Map<TimeOfDay, List<TrainingSession>>> timetable;
    private final Map<DayOfWeek, Map<TimeOfDay, List<TrainingSession>>> readOnlyTimetable;
    private final Map<Coach, Integer> trainingsTableCounter;

    public Timetable() {
        timetable = new HashMap<>();
        readOnlyTimetable = new HashMap<>();
        trainingsTableCounter = new HashMap<>();
    }

    public void addNewTrainingSession(TrainingSession trainingSession) {
        // Сохраняем занятие в расписании.
        DayOfWeek dayOfWeek = trainingSession.getDayOfWeek();
        TimeOfDay timeOfDay = trainingSession.getTimeOfDay();
        Map<TimeOfDay, List<TrainingSession>> trainingSessionsForDay = timetable.get(dayOfWeek);

        if (trainingSessionsForDay == null) {
            trainingSessionsForDay = new TreeMap<>();
            Map<TimeOfDay, List<TrainingSession>> readOnlyTrainingSessionsForDay = new TreeMap<>();
            List<TrainingSession> trainingSessionsForDayAndTime = new ArrayList<>();
            trainingSessionsForDayAndTime.add(trainingSession);
            trainingSessionsForDay.put(timeOfDay, trainingSessionsForDayAndTime);
            readOnlyTrainingSessionsForDay.put(timeOfDay, Collections.unmodifiableList(trainingSessionsForDayAndTime));
            timetable.put(dayOfWeek, trainingSessionsForDay);
            readOnlyTimetable.put(dayOfWeek, Collections.unmodifiableMap(readOnlyTrainingSessionsForDay));
        } else {
            List<TrainingSession> trainingSessionsForDayAndTime = trainingSessionsForDay.get(timeOfDay);
            if (trainingSessionsForDayAndTime == null) {
                trainingSessionsForDayAndTime = new ArrayList<>();
                trainingSessionsForDay.put(timeOfDay, trainingSessionsForDayAndTime);
            }
            trainingSessionsForDayAndTime.add(trainingSession);

            Map<TimeOfDay, List<TrainingSession>> readOnlyTrainingSessionsForDay = new TreeMap<>();
            for (Map.Entry<TimeOfDay, List<TrainingSession>> entry : trainingSessionsForDay.entrySet()) {
                readOnlyTrainingSessionsForDay.put(entry.getKey(), Collections.unmodifiableList(entry.getValue()));
            }
            readOnlyTimetable.put(dayOfWeek, Collections.unmodifiableMap(readOnlyTrainingSessionsForDay));
        }

        trainingsTableCounter.merge(trainingSession.getCoach(), 1, Integer::sum);
    }

    public List<CounterOfTrainings> getCountByCoaches() {
        List<CounterOfTrainings> counterOfTrainingsList = new ArrayList<>();
        for (Map.Entry<Coach, Integer> entry : trainingsTableCounter.entrySet()) {
            counterOfTrainingsList.add(new CounterOfTrainings(entry.getKey(), entry.getValue()));
        }
        Collections.sort(counterOfTrainingsList);
        return counterOfTrainingsList;
    }

    public Map<Coach, Integer> getTrainingsTableCounter() {
        return Collections.unmodifiableMap(trainingsTableCounter);
    }

    public Map<TimeOfDay, List<TrainingSession>> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        Map<TimeOfDay, List<TrainingSession>> trainingSessionsForDay = readOnlyTimetable.get(dayOfWeek);
        if (trainingSessionsForDay == null) {
            return Collections.emptyMap();
        } else {
            return Collections.unmodifiableMap(trainingSessionsForDay);
        }
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        Map<TimeOfDay, List<TrainingSession>> trainingSessionsForDay = readOnlyTimetable.get(dayOfWeek);
        if (trainingSessionsForDay == null) {
            return Collections.emptyList();
        } else {
            List<TrainingSession> trainingSessionsForDayAndTime = trainingSessionsForDay.get(timeOfDay);
            if (trainingSessionsForDayAndTime == null) {
                return Collections.emptyList();
            } else {
                return trainingSessionsForDayAndTime;
            }
        }
    }
}
