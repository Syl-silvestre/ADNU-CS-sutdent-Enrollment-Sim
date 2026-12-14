package service;

import java.time.LocalTime;
import model.Student;
import model.Ticket;

public class TicketMachine {

    private long nextTicketNumber = 1;

    public Ticket issueTicket(Student student) {
        return issueTicket(student, LocalTime.now());
    }

    public Ticket issueTicket(Student student, LocalTime issuedAt) {

        if (student == null || issuedAt == null) {
            throw new IllegalArgumentException(
                    "Student and issue time are required."
            );
        }

        Ticket ticket = new Ticket(
                nextTicketNumber,
                student,
                issuedAt
        );

        nextTicketNumber++;

        return ticket;
    }

    public long getNextTicketNumber() {
        return nextTicketNumber;
    }
}