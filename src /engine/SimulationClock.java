package engine;

import java.time.LocalTime;

public final class SimulationClock {

    private final LocalTime startTime;
    private long currentMinute;

    public SimulationClock(LocalTime startTime) {

        if (startTime == null) {
            throw new IllegalArgumentException(
                    "Start time cannot be null.");
        }

        this.startTime = startTime;
    }

    public long getCurrentMinute() {
        return currentMinute;
    }

    public LocalTime getCurrentTime() {
        return startTime.plusMinutes(currentMinute);
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void advanceBy(long minutes) {

        if (minutes < 0) {
            throw new IllegalArgumentException(
                    "Clock cannot advance by a negative duration.");
        }

        currentMinute = Math.addExact(
                currentMinute, minutes);
    }

    public void advanceTo(long minute) {

        if (minute < currentMinute) {
            throw new IllegalArgumentException(
                    "Clock cannot move backwards.");
        }

        currentMinute = minute;
    }
}