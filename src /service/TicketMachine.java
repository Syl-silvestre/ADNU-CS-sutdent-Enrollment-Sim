package service;

import java.time.LocalTime;
import model.Student;
import model.Ticket;

public final class TicketMachine {

    private long nextTicketNumber;

    public TicketMachine() {
        this(1);
    }

    public TicketMachine(long firstTicketNumber) {
        if (firstTicketNumber < 1) {
            throw new IllegalArgumentException(
                    "First ticket number must be positive.");
        }
        nextTicketNumber = firstTicketNumber;
    }

    public Ticket issueTicket(Student student, LocalTime issuedAt) {
        Ticket ticket = new Ticket(nextTicketNumber, student, issuedAt);
        nextTicketNumber = Math.incrementExact(nextTicketNumber);
        return ticket;
    }
}