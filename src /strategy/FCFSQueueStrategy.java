
package strategy;

import java.util.Queue;
import model.Ticket;

public final class FCFSQueueStrategy implements QueueStrategy {

    @Override
    public Ticket selectNext(Queue<Ticket> tickets) {

        if (tickets == null) {
            throw new IllegalArgumentException(
                    "Ticket queue cannot be null.");
        }

        return tickets.poll();
    }
}