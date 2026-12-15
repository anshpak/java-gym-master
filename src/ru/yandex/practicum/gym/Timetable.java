package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private final Map<DayOfWeek, Map<TimeOfDay, List<TrainingSession>>> timetable;

    public Timetable() {
        timetable = new HashMap<>();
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
    }

    public Map<TimeOfDay, List<TrainingSession>> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        Map<TimeOfDay, List<TrainingSession>> trainingSessionsForDay = timetable.get(dayOfWeek);
        if (trainingSessionsForDay == null) {
            return Collections.emptyMap();
        } else {
            return Collections.unmodifiableMap(trainingSessionsForDay);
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
                return Collections.unmodifiableList(trainingSessionsForDay.get(timeOfDay));
            }
        }
    }
}
