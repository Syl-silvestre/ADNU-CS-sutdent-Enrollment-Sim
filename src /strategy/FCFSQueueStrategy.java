package strategy;

import model.Ticket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class FCFSQueueStrategy implements QueueStrategy {

    private final Queue<Ticket> queue;

    public FCFSQueueStrategy() {
        queue = new ArrayDeque<>();
    }

    @Override
    public void add(Ticket ticket) {
        if (ticket == null) {
            throw new IllegalArgumentException(
                    "Ticket cannot be null."
            );
        }

        queue.offer(ticket);
    }

    @Override
    public Ticket next() {
        return queue.poll();
    }

    @Override
    public boolean isEmpty() {
        return queue.isEmpty();
    }

    @Override
    public int size() {
        return queue.size();
    }

    @Override
    public List<Ticket> drain() {
        List<Ticket> remaining = new ArrayList<>();

        while (!queue.isEmpty()) {
            remaining.add(queue.poll());
        }

        return remaining;
    }
}