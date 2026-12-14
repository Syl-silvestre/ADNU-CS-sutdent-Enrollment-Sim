package engine;

import java.util.concurrent.atomic.AtomicLong;

public abstract class SimulationEvent
        implements Comparable<SimulationEvent> {

    private static final AtomicLong NEXT_SEQUENCE =
            new AtomicLong();

    private final long minute;
    private final long sequence;

    protected SimulationEvent(long minute) {

        if (minute < 0) {
            throw new IllegalArgumentException(
                    "Event minute cannot be negative.");
        }

        this.minute = minute;
        this.sequence = NEXT_SEQUENCE.getAndIncrement();
    }

    public final long getMinute() {
        return minute;
    }

    @Override
    public final int compareTo(SimulationEvent other) {

        if (other == null) {
            throw new NullPointerException(
                    "Cannot compare to a null event.");
        }

        int timeOrder = Long.compare(
                minute, other.minute);

        return timeOrder != 0
                ? timeOrder
                : Long.compare(sequence, other.sequence);
    }
}