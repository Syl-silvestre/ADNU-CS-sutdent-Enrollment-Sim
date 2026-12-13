package service;

import model.Student;
import model.Ticket;

public class TicketMachine {
    private int nextNumber = 1;

    public Ticket issue(Student s, double now) {
        Ticket t = new Ticket(nextNumber++, now);
        s.setTicket(t);
        return t;
    }
}
