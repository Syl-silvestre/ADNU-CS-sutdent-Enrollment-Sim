package engine;

import java.util.PriorityQueue;

public final class EventQueue {

    private final PriorityQueue<SimulationEvent> events =
            new PriorityQueue<>();

    public void add(SimulationEvent event) {

        if (event == null) {
            throw new IllegalArgumentException(
                    "Event cannot be null.");
        }

        events.add(event);
    }

    public SimulationEvent poll() {
        return events.poll();
    }

    public SimulationEvent peek() {
        return events.peek();
    }

    public boolean isEmpty() {
        return events.isEmpty();
    }

    public int size() {
        return events.size();
    }

    public void clear() {
        events.clear();
    }
}