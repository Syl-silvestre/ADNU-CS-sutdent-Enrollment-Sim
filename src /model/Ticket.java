package model;

import java.time.LocalTime;

public class Ticket {

    private final long ticketNumber;
    private final Student student;
    private final LocalTime issuedAt;

    public Ticket(long ticketNumber, Student student, LocalTime issuedAt) {

        if (ticketNumber <= 0) {
            throw new IllegalArgumentException("Ticket number must be positive.");
        }

        if (student == null || issuedAt == null) {
            throw new IllegalArgumentException("Student and issue time are required.");
        }

        this.ticketNumber = ticketNumber;
        this.student = student;
        this.issuedAt = issuedAt;
    }

    public long getTicketNumber() {
        return ticketNumber;
    }

    public Student getStudent() {
        return student;
    }

    public LocalTime getIssuedAt() {
        return issuedAt;
    }

    public String getFormattedTicketNumber() {
        return String.format("CO-%04d", ticketNumber);
    }

    @Override
    public String toString() {
        return "Ticket Number: " + getFormattedTicketNumber()
                + "\nStudent: " + student.getFullName()
                + "\nIssued At: " + issuedAt;
    }
}