package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private final Map<DayOfWeek, Map<TimeOfDay, List<TrainingSession>>> timetable;
    private final Map<Coach, Integer> trainingsTableCounter;

    public Timetable() {
        timetable = new HashMap<>();
        trainingsTableCounter = new HashMap<>();
    }

    public void addNewTrainingSession(TrainingSession trainingSession) {
        // Сохраняем занятие в расписании.
        Map<TimeOfDay, List<TrainingSession>> trainingSessionsForDay = timetable.get(trainingSession.getDayOfWeek());
        if (trainingSessionsForDay == null) {
            trainingSessionsForDay = new TreeMap<>();
            List<TrainingSession> trainingSessionsForDayAndTime = new ArrayList<>();
            trainingSessionsForDayAndTime.add(trainingSession);
            trainingSessionsForDay.put(trainingSession.getTimeOfDay(), trainingSessionsForDayAndTime);
            timetable.put(trainingSession.getDayOfWeek(), trainingSessionsForDay);
        } else {
            List<TrainingSession> trainingSessionsForDayAndTime = trainingSessionsForDay.get(trainingSession
                    .getTimeOfDay());
            if (trainingSessionsForDayAndTime == null) {
                trainingSessionsForDayAndTime = new ArrayList<>();
                trainingSessionsForDayAndTime.add(trainingSession);
                trainingSessionsForDay.put(trainingSession.getTimeOfDay(), trainingSessionsForDayAndTime);
            } else {
                trainingSessionsForDayAndTime.add(trainingSession);
            }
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
        Map<TimeOfDay, List<TrainingSession>> trainingSessionsForDay = timetable.get(dayOfWeek);
        if (trainingSessionsForDay == null) {
            return Collections.emptyMap();
        } else {
            Map<TimeOfDay, List<TrainingSession>> unmodifiableTrainingSessionsForDay = new HashMap<>();
            for (Map.Entry<TimeOfDay, List<TrainingSession>> timeOfDayEntry : trainingSessionsForDay.entrySet()) {
                unmodifiableTrainingSessionsForDay.put(timeOfDayEntry.getKey(),
                            Collections.unmodifiableList(timeOfDayEntry.getValue()));
            }
            return Collections.unmodifiableMap(unmodifiableTrainingSessionsForDay);
        }
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        Map<TimeOfDay, List<TrainingSession>> trainingSessionsForDay = timetable.get(dayOfWeek);
        if (trainingSessionsForDay == null) {
            return Collections.emptyList();
        } else {
            List<TrainingSession> trainingSessionsForDayAndTime = trainingSessionsForDay.get(timeOfDay);
            if (trainingSessionsForDayAndTime == null) {
                return Collections.emptyList();
            } else {
                return Collections.unmodifiableList(trainingSessionsForDayAndTime);
            }
        }
    }
}
