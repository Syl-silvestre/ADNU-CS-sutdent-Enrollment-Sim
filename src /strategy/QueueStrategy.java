package strategy;

import java.util.Queue;
import model.Ticket;

public interface QueueStrategy {

    Ticket selectNext(Queue<Ticket> tickets);
}