package service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import model.ServiceWindow;
import model.Ticket;

public final class WindowDispatcher {

    private final List<ServiceWindow> windows;
    private final TicketQueue ticketQueue;

    public WindowDispatcher(
            List<ServiceWindow> windows,
            TicketQueue ticketQueue) {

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

    public Ticket dispatchNextTicket(ServiceWindow window) {

        if (window == null || !windows.contains(window)) {
            throw new IllegalArgumentException(
                    "Window must belong to this dispatcher.");
        }

        if (!window.isAvailable() || ticketQueue.isEmpty()) {
            return null;
        }

        Ticket ticket = ticketQueue.dequeue();

        if (ticket == null) {
            return null;
        }

        if (!window.startService(ticket)) {
            ticketQueue.enqueue(ticket);

            throw new IllegalStateException(
                    "An available window could not start service.");
        }

        return ticket;
    }

    public List<ServiceWindow> getWindows() {
        return windows;
    }
}