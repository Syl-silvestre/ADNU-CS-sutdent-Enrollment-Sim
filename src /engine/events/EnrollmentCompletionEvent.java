package engine.events;

import engine.SimulationEvent;
import model.ServiceWindow;
import model.Ticket;

public final class EnrollmentCompletionEvent
        extends SimulationEvent {

    private final Ticket ticket;
    private final ServiceWindow window;

    public EnrollmentCompletionEvent(
            long minute,
            Ticket ticket,
            ServiceWindow window) {

        super(minute);

        if (ticket == null || window == null) {
            throw new IllegalArgumentException(
                    "Ticket and service window are required.");
        }

        this.ticket = ticket;
        this.window = window;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public ServiceWindow getWindow() {
        return window;
    }
}