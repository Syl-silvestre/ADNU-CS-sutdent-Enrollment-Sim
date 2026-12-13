
package service;

import model.Student;
import model.Ticket;
import java.time.LocalTime;

public class TicketMachine {

    private long nextTicketNumber;

    public TicketMachine() {
        this.nextTicketNumber = 1;
    }

    public Ticket issueTicket(Student student) {

        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }

        Ticket ticket = new Ticket(
                nextTicketNumber,
                student,
                LocalTime.now()
        );

        nextTicketNumber++;

        return ticket;
    }

    public long getNextTicketNumber() {
        return nextTicketNumber;
    }
}