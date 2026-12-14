package engine.events;

import engine.SimulationEvent;
import model.Ticket;

public final class TicketIssuedEvent extends SimulationEvent {

    private final Ticket ticket;

    public TicketIssuedEvent(long minute, Ticket ticket) {
        super(minute);
        if (ticket == null) {
            throw new IllegalArgumentException("Ticket cannot be null.");
        }
        this.ticket = ticket;
    }

    public Ticket getTicket() {
        return ticket;
    }
}