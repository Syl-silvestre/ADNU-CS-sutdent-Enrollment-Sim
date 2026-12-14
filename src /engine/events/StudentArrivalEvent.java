package engine.events;

import engine.SimulationEvent;
import model.Student;

public final class StudentArrivalEvent
        extends SimulationEvent {

    private final Student student;

    public StudentArrivalEvent(
            long minute,
            Student student) {

        super(minute);

        if (student == null) {
            throw new IllegalArgumentException(
                    "Student cannot be null.");
        }

        this.student = student;
    }

    public Student getStudent() {
        return student;
    }
}