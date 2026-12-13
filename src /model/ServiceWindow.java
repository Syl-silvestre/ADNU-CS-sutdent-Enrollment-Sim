package model;

public class ServiceWindow {

    private final int windowNumber;

    private Ticket currentTicket;
    private boolean available;

    public ServiceWindow(int windowNumber) {

        if (windowNumber < 1 || windowNumber > 4) {
            throw new IllegalArgumentException(
                    "Window number must be between 1 and 4."
            );
        }

        this.windowNumber = windowNumber;
        this.currentTicket = null;
        this.available = true;
    }

    public int getWindowNumber() {
        return windowNumber;
    }

    public Ticket getCurrentTicket() {
        return currentTicket;
    }

    public Student getCurrentStudent() {
        return currentTicket == null
                ? null
                : currentTicket.getStudent();
    }

    public boolean isAvailable() {
        return available;
    }

    public boolean startService(Ticket ticket) {

        if (!available || ticket == null) {
            return false;
        }

        currentTicket = ticket;
        available = false;

        return true;
    }

    public void completeService() {
        currentTicket = null;
        available = true;
    }

    @Override
    public String toString() {
        return "Window " + windowNumber
                + " - " + (available
                ? "Available"
                : "Serving " + currentTicket.getStudent().getFullName());
    }
}