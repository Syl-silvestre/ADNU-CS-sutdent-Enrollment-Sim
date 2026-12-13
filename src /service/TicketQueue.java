package service;

import model.Student;
import strategy.QueueStrategy;
import java.util.List;

/** The centralized queue of ticketed students. The ordering rule (FCFS) comes from the QueueStrategy. */
public class TicketQueue {
    private final QueueStrategy strategy;

    public TicketQueue(QueueStrategy strategy) { this.strategy = strategy; }

    public void add(Student s) { strategy.add(s); }
    public Student next() { return strategy.next(); }
    public boolean isEmpty() { return strategy.isEmpty(); }
    public int size() { return strategy.size(); }

    /** Removes and returns everyone still waiting (used at closing time). */
    public List<Student> drain() { return strategy.drain(); }
}
