package service;

import java.util.ArrayDeque;
import java.util.Queue;
import model.Ticket;
import strategy.FCFSQueueStrategy;
import strategy.QueueStrategy;

public final class TicketQueue {

    private final Queue<Ticket> tickets = new ArrayDeque<>();
    private final QueueStrategy strategy;

    public TicketQueue() {
        this(new FCFSQueueStrategy());
    }

    public TicketQueue(QueueStrategy strategy) {

        if (strategy == null) {
            throw new IllegalArgumentException(
                    "Queue strategy cannot be null.");
        }

        this.strategy = strategy;
    }

    public void enqueue(Ticket ticket) {

        if (ticket == null) {
            throw new IllegalArgumentException(
                    "Ticket cannot be null.");
        }

        tickets.add(ticket);
    }

    public Ticket dequeue() {
        return strategy.selectNext(tickets);
    }

    public Ticket peek() {
        return tickets.peek();
    }

    public boolean isEmpty() {
        return tickets.isEmpty();
    }

    public int size() {
        return tickets.size();
    }
}