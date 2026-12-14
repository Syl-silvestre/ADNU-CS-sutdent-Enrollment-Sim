package strategy;

import model.Ticket;
import java.util.List;

public interface QueueStrategy {

    void add(Ticket ticket);

    Ticket next();

    boolean isEmpty();

    int size();

    List<Ticket> drain();
}