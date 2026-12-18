package ru.yandex.practicum.gym;

import java.util.Objects;

public class Group {
    // Название группы.
    private final String title;
    // Тип (взрослая или детская).
    private final Age age;
    // Длительность (в минутах).
    private final int duration;

    public Group(String title, Age age, int duration) {
        this.title = title;
        this.age = age;
        this.duration = duration;
    }

    public String getTitle() {
        return title;
    }

    public Age getAge() {
        return age;
    }

    public int getDuration() {
        return duration;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        } else if (o == null || getClass() != o.getClass()) {
            return false;
        } else {
            Group otherGroup = (Group) o;
            return Objects.equals(title, otherGroup.getTitle())
                    && Objects.equals(age, otherGroup.getAge())
                    && Objects.equals(duration, otherGroup.getDuration());
        }
    }

    public int hashCode() {
        return Objects.hash(title, age, duration);
    }
}
