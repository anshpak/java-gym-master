package ru.yandex.practicum.gym;

import java.util.Objects;

public class CounterOfTrainings implements Comparable<CounterOfTrainings> {

    private final Coach coach;
    private final int counter;

    public CounterOfTrainings(Coach coach, Integer counter) {
        this.coach = coach;
        this.counter = counter;
    }

    @Override
    public int compareTo(CounterOfTrainings o) {
        return o.counter - counter;
    }

    public Coach getCoach() {
        return coach;
    }

    public int getCounter() {
        return counter;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        } else if (o == null || getClass() != o.getClass()) {
            return false;
        } else {
            CounterOfTrainings otherCounterOfTrainings = (CounterOfTrainings) o;
            return Objects.equals(coach, otherCounterOfTrainings.getCoach()) && Objects.equals(counter,
                    otherCounterOfTrainings.getCounter());
        }
    }

    @Override
    public int hashCode() {
        return Objects.hash(coach, counter);
    }

    @Override
    public String toString() {
        return coach + ": " + counter;
    }

}
