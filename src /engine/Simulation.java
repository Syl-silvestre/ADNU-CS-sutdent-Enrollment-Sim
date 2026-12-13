package engine;

import java.time.LocalTime;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

import model.ServiceWindow;
import model.Student;
import model.Ticket;

public class Simulation {

    private final List<Student> students;
    private final int windowCount;
    private final long arrivalIntervalMinutes;
    private final long serviceDurationMinutes;
    private final LocalTime startTime;

    public Simulation(
            List<Student> students,
            int windowCount,
            long arrivalIntervalMinutes,
            long serviceDurationMinutes,
            LocalTime startTime) {

        if (students == null) {
            throw new IllegalArgumentException("Students cannot be null.");
        }
        for (Student student : students) {
            if (student == null) {
                throw new IllegalArgumentException(
                        "Students cannot contain null.");
            }
        }
        if (windowCount < 1 || windowCount > 4) {
            throw new IllegalArgumentException(
                    "Window count must be between 1 and 4.");
        }
        if (arrivalIntervalMinutes < 0) {
            throw new IllegalArgumentException(
                    "Arrival interval cannot be negative.");
        }
        if (serviceDurationMinutes < 1) {
            throw new IllegalArgumentException(
                    "Service duration must be at least one minute.");
        }
        if (startTime == null) {
            throw new IllegalArgumentException("Start time cannot be null.");
        }

        this.students = Collections.unmodifiableList(
                new ArrayList<>(students));
        this.windowCount = windowCount;
        this.arrivalIntervalMinutes = arrivalIntervalMinutes;
        this.serviceDurationMinutes = serviceDurationMinutes;
        this.startTime = startTime;
    }

    public SimulationResult run() {
        Comparator<Event> eventOrder = Comparator
                .comparingLong((Event event) -> event.minute)
                .thenComparingLong(event -> event.sequence);
        PriorityQueue<Event> events = new PriorityQueue<>(eventOrder);
        Queue<WaitingStudent> waitingStudents = new ArrayDeque<>();
        ServiceWindow[] windows = new ServiceWindow[windowCount];

        for (int i = 0; i < windowCount; i++) {
            windows[i] = new ServiceWindow(i + 1);
        }

        long sequence = 0;
        for (int i = 0; i < students.size(); i++) {
            long arrivalMinute = Math.multiplyExact(
                    i, arrivalIntervalMinutes);
            events.add(Event.arrival(arrivalMinute, sequence++, i));
        }

        long totalWaitingMinutes = 0;
        long successfulEnrollments = 0;
        long unsuccessfulEnrollments = 0;
        long elapsedMinutes = 0;

        while (!events.isEmpty()) {
            Event event = events.remove();
            elapsedMinutes = Math.max(elapsedMinutes, event.minute);

            if (event.type == EventType.ARRIVAL) {
                Student student = students.get(event.studentIndex);
                Ticket ticket = new Ticket(
                        event.studentIndex + 1L,
                        student,
                        startTime.plusMinutes(event.minute));
                waitingStudents.add(new WaitingStudent(ticket, event.minute));
            } else {
                ServiceWindow window = windows[event.windowIndex];
                Student student = window.getCurrentStudent();
                if (student == null) {
                    throw new IllegalStateException(
                            "A completion event has no student in service.");
                }

                window.completeService();
                if (student.isEligibleForEnrollment()) {
                    successfulEnrollments++;
                } else {
                    unsuccessfulEnrollments++;
                }
            }

            for (int i = 0; i < windows.length; i++) {
                ServiceWindow window = windows[i];
                if (window.isAvailable() && !waitingStudents.isEmpty()) {
                    WaitingStudent nextStudent = waitingStudents.remove();
                    if (!window.startService(nextStudent.ticket)) {
                        throw new IllegalStateException(
                                "An available window could not start service.");
                    }

                    totalWaitingMinutes += event.minute - nextStudent.arrivalMinute;
                    long completionMinute = Math.addExact(
                            event.minute, serviceDurationMinutes);
                    events.add(Event.completion(
                            completionMinute,
                            sequence++,
                            i));
                }
            }
        }

        double averageWaitingMinutes = students.isEmpty()
                ? 0.0
                : (double) totalWaitingMinutes / students.size();

        return new SimulationResult(
                students.size(),
                successfulEnrollments,
                unsuccessfulEnrollments,
                averageWaitingMinutes,
                elapsedMinutes);
    }

    private enum EventType {
        ARRIVAL,
        COMPLETION
    }

    private static final class Event {

        private final long minute;
        private final long sequence;
        private final EventType type;
        private final int studentIndex;
        private final int windowIndex;

        private Event(
                long minute,
                long sequence,
                EventType type,
                int studentIndex,
                int windowIndex) {
            this.minute = minute;
            this.sequence = sequence;
            this.type = type;
            this.studentIndex = studentIndex;
            this.windowIndex = windowIndex;
        }

        private static Event arrival(long minute, long sequence, int studentIndex) {
            return new Event(
                    minute, sequence, EventType.ARRIVAL, studentIndex, -1);
        }

        private static Event completion(
                long minute, long sequence, int windowIndex) {
            return new Event(
                    minute,
                    sequence,
                    EventType.COMPLETION,
                    -1,
                    windowIndex);
        }
    }

    private static final class WaitingStudent {

        private final Ticket ticket;
        private final long arrivalMinute;

        private WaitingStudent(Ticket ticket, long arrivalMinute) {
            this.ticket = ticket;
            this.arrivalMinute = arrivalMinute;
        }
    }

    public static final class SimulationResult {

        private final int totalStudents;
        private final long successfulEnrollments;
        private final long unsuccessfulEnrollments;
        private final double averageWaitingMinutes;
        private final long elapsedMinutes;

        private SimulationResult(
                int totalStudents,
                long successfulEnrollments,
                long unsuccessfulEnrollments,
                double averageWaitingMinutes,
                long elapsedMinutes) {
            this.totalStudents = totalStudents;
            this.successfulEnrollments = successfulEnrollments;
            this.unsuccessfulEnrollments = unsuccessfulEnrollments;
            this.averageWaitingMinutes = averageWaitingMinutes;
            this.elapsedMinutes = elapsedMinutes;
        }

        public int getTotalStudents() {
            return totalStudents;
        }

        public long getSuccessfulEnrollments() {
            return successfulEnrollments;
        }

        public long getUnsuccessfulEnrollments() {
            return unsuccessfulEnrollments;
        }

        public double getAverageWaitingMinutes() {
            return averageWaitingMinutes;
        }

        public long getElapsedMinutes() {
            return elapsedMinutes;
        }
    }
}