package service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.ServiceWindow;
import model.Ticket;

public final class WindowDispatcher {

    private final List<ServiceWindow> windows;
    private final TicketQueue ticketQueue;

    public WindowDispatcher(List<ServiceWindow> windows, TicketQueue ticketQueue) {
        if (windows == null || ticketQueue == null) {
            throw new IllegalArgumentException(
                    "Windows and ticket queue are required.");
        }
        if (windows.isEmpty()) {
            throw new IllegalArgumentException(
                    "At least one service window is required.");
        }
        for (ServiceWindow window : windows) {
            if (window == null) {
                throw new IllegalArgumentException(
                        "Windows cannot contain null.");
            }
        }
        this.windows = Collections.unmodifiableList(
                new ArrayList<>(windows));
        this.ticketQueue = ticketQueue;
    }

    public int dispatchWaitingTickets() {
        int dispatched = 0;
        for (ServiceWindow window : windows) {
            if (!ticketQueue.isEmpty() && window.isAvailable()) {
                Ticket ticket = ticketQueue.dequeue();
                if (!window.startService(ticket)) {
                    if (ticket != null) {
                        ticketQueue.enqueue(ticket);
                    }
                    throw new IllegalStateException(
                            "An available window could not start service.");
                }
                dispatched++;
            }
        }
        return dispatched;
    }

    public List<ServiceWindow> getWindows() {
        return windows;
    }
}