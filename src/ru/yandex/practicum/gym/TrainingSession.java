package ru.yandex.practicum.gym;

import java.util.Objects;

public class TrainingSession {

    // Группа.
    private final Group group;
    // Тренер.
    private final Coach coach;
    // День недели.
    private final DayOfWeek dayOfWeek;
    // Время начала занятия.
    private final TimeOfDay timeOfDay;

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

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        } else if (o == null || getClass() != o.getClass()) {
            return false;
        } else {
            TrainingSession otherTrainingSession = (TrainingSession) o;
            return Objects.equals(group, otherTrainingSession.getGroup())
                    && Objects.equals(coach, otherTrainingSession.getCoach())
                    && Objects.equals(dayOfWeek, otherTrainingSession.getDayOfWeek())
                    && Objects.equals(timeOfDay, otherTrainingSession.getTimeOfDay());
        }
    }

    public int hashCode() {
        return Objects.hash(group, coach, dayOfWeek, timeOfDay);
    }
}
