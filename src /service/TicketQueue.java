package service;

import model.Ticket;
import strategy.FCFSQueueStrategy;
import strategy.QueueStrategy;

import java.util.List;

public class TicketQueue {

    private final QueueStrategy strategy;

    public TicketQueue() {
        strategy = new FCFSQueueStrategy();
    }

    public void add(Ticket ticket) {
        strategy.add(ticket);
    }

    public Ticket next() {
        return strategy.next();
    }

    public boolean isEmpty() {
        return strategy.isEmpty();
    }

    public int size() {
        return strategy.size();
    }

    public List<Ticket> drain() {
        return strategy.drain();
    }
}