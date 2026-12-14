package engine;

import config.SimulationConfig;
import engine.events.EnrollmentCompletionEvent;
import engine.events.OfficeResumeEvent;
import engine.events.StudentArrivalEvent;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import model.AcademicStatus;
import model.EnrollmentRecord;
import model.ServiceWindow;
import model.Student;
import model.Ticket;
import service.EnrollmentService;
import service.TicketMachine;
import service.TicketQueue;
import service.WindowDispatcher;

public final class Simulation {

    private final List<Student> students;
    private final SimulationConfig config;

    private final List<EnrollmentRecord> enrollmentRecords =
            new ArrayList<>();

    private final List<Ticket> unservedTickets =
            new ArrayList<>();

    public Simulation(
            List<Student> students,
            SimulationConfig config) {

        if (students == null || config == null) {
            throw new IllegalArgumentException(
                    "Students and configuration are required.");
        }

        if (students.size() != config.getTotalStudents()) {
            throw new IllegalArgumentException(
                    "Generated student count must match configuration.");
        }

        for (Student student : students) {
            if (student == null) {
                throw new IllegalArgumentException(
                        "Students cannot contain null.");
            }
        }

        this.students = Collections.unmodifiableList(
                new ArrayList<>(students));

        this.config = config;
    }

    public StatisticsCollector run() {

        EventQueue events = new EventQueue();

        SimulationClock clock =
                new SimulationClock(config.getStartTime());

        int actualMissingRequirements = 0;

        for (Student student : students) {
            if (student.getAcademicStatus()
                    == AcademicStatus.CONDITIONAL) {

                actualMissingRequirements++;
            }
        }

        StatisticsCollector statistics =
                new StatisticsCollector(
                        students.size(),
                        actualMissingRequirements);

        // INITIALIZE SIMULATION TIMES
        statistics.setSimulationStartTime(
                config.getStartTime());

        statistics.setScheduledClosingTime(
                config.getStartTime().plusMinutes(
                        SimulationConfig.CLOSING_MINUTE));

        TicketMachine ticketMachine = new TicketMachine();

        TicketQueue ticketQueue = new TicketQueue();

        EnrollmentService enrollmentService =
                new EnrollmentService();

        // Create service windows.
        List<ServiceWindow> windows = new ArrayList<>();

        for (int i = 1; i <= config.getWindowCount(); i++) {
            windows.add(new ServiceWindow(i));
        }

        WindowDispatcher dispatcher =
                new WindowDispatcher(windows, ticketQueue);

        // Track each ticket's arrival time.
        Map<Long, Long> arrivalMinuteByTicket =
                new HashMap<>();

        // Track the service duration of each active window.
        Map<ServiceWindow, Long> activeDurationByWindow =
                new HashMap<>();

        enrollmentRecords.clear();
        unservedTickets.clear();

        // Schedule office reopening at 1:00 PM.
        events.add(
                new OfficeResumeEvent(
                        SimulationConfig.AFTERNOON_START_MINUTE));

        /*
         * Generate arrival events.
         *
         * Arrival intervals use operating minutes.
         * The lunch hour is excluded.
         */

        for (int i = 0; i < students.size(); i++) {

            long businessMinute = Math.multiplyExact(
                    (long) i,
                    config.getArrivalIntervalMinutes());

            if (businessMinute >=
                    SimulationConfig.TOTAL_OPERATING_MINUTES) {
                continue;
            }

            long wallMinute;

            if (businessMinute <
                    SimulationConfig.MORNING_END_MINUTE) {

                wallMinute = businessMinute;

            } else {

                wallMinute = businessMinute + 60;
            }

            events.add(
                    new StudentArrivalEvent(
                            wallMinute,
                            students.get(i)));
        }

        // MAIN SIMULATION EVENT LOOP
        while (!events.isEmpty()) {

            SimulationEvent event = events.poll();

            if (event == null) {
                break;
            }

            // Stop processing events after office closing.
            if (event.getMinute() >
                    SimulationConfig.CLOSING_MINUTE) {
                break;
            }

            clock.advanceTo(event.getMinute());

            // STUDENT ARRIVAL
            if (event instanceof StudentArrivalEvent) {

                Student student =
                        ((StudentArrivalEvent) event).getStudent();

                Ticket ticket = ticketMachine.issueTicket(
                        student,
                        clock.getCurrentTime());

                ticketQueue.enqueue(ticket);

                arrivalMinuteByTicket.put(
                        ticket.getTicketNumber(),
                        clock.getCurrentMinute());

                statistics.recordStudentArrival();

                System.out.printf(
                        "[%s] ISSUED %s for %s | Queue: %d%n",
                        clock.getCurrentTime(),
                        ticket.getFormattedTicketNumber(),
                        student.getFullName(),
                        ticketQueue.size());
            }

            // ENROLLMENT COMPLETION
            else if (event instanceof EnrollmentCompletionEvent) {

                EnrollmentCompletionEvent completion =
                        (EnrollmentCompletionEvent) event;

                ServiceWindow window =
                        completion.getWindow();

                Ticket activeTicket =
                        window.getCurrentTicket();

                if (activeTicket == null
                        || activeTicket.getTicketNumber()
                        != completion.getTicket().getTicketNumber()) {

                    throw new IllegalStateException(
                            "Completion event does not match the active ticket.");
                }

                Long serviceMinutes =
                        activeDurationByWindow.remove(window);

                if (serviceMinutes == null) {
                    throw new IllegalStateException(
                            "Missing service duration for active window.");
                }

                LocalDateTime processedAt =
                        LocalDate.now().atTime(
                                clock.getCurrentTime());

                EnrollmentRecord record =
                        enrollmentService.process(
                                activeTicket,
                                processedAt);

                enrollmentRecords.add(record);

                System.out.printf(
                        "[%s] Window %d COMPLETED %s | %s%n",
                        clock.getCurrentTime(),
                        window.getWindowNumber(),
                        activeTicket.getFormattedTicketNumber(),
                        record.getStatus());

                statistics.recordEnrollment(
                        record.getStatus());

                statistics.recordWindowBusyTime(
                        window.getWindowNumber(),
                        serviceMinutes);

                window.completeService();
            }

            // OFFICE REOPENS
            else if (event instanceof OfficeResumeEvent) {

                System.out.println(
                        "\n[1:00 PM] Enrollment office has reopened.\n");
            }

            // Dispatch students to available windows.
            dispatchIfPossible(
                    clock,
                    events,
                    dispatcher,
                    ticketQueue,
                    arrivalMinuteByTicket,
                    activeDurationByWindow,
                    statistics);
        }

        /*
         * At closing, collect students who were not served.
         * This includes students still waiting and students
         * who are still assigned to a service window.
         */

        unservedTickets.clear();

        while (!ticketQueue.isEmpty()) {
            unservedTickets.add(ticketQueue.dequeue());
        }

        for (ServiceWindow window : windows) {

            if (!window.isAvailable()
                    && window.getCurrentTicket() != null) {

                unservedTickets.add(
                        window.getCurrentTicket());
            }
        }

        statistics.setUnservedStudents(
                unservedTickets.size());

        statistics.setNotArrivedStudents(
                students.size() - statistics.getArrivedStudents());

        // SAVE ACTUAL SIMULATION FINISH TIME
        statistics.setActualFinishTime(
                clock.getCurrentTime());

        return statistics;
    }

    private void dispatchIfPossible(
            SimulationClock clock,
            EventQueue events,
            WindowDispatcher dispatcher,
            TicketQueue ticketQueue,
            Map<Long, Long> arrivalMinuteByTicket,
            Map<ServiceWindow, Long> activeDurationByWindow,
            StatisticsCollector statistics) {

        long now = clock.getCurrentMinute();

        // Check whether the office is currently open.
        boolean officeOpen =
                now < SimulationConfig.MORNING_END_MINUTE
                || (now >= SimulationConfig.AFTERNOON_START_MINUTE
                && now < SimulationConfig.CLOSING_MINUTE);

        if (!officeOpen || ticketQueue.isEmpty()) {
            return;
        }

        for (ServiceWindow window : dispatcher.getWindows()) {

            if (ticketQueue.isEmpty()) {
                break;
            }

            if (!window.isAvailable()) {
                continue;
            }

            // Every student takes exactly 5 minutes.
            long serviceMinutes =
                    SimulationConfig.SERVICE_DURATION_MINUTES;

            long finishMinute =
                    calculateCompletionMinute(
                            now,
                            serviceMinutes);

            /*
             * Do not start service if it cannot finish
             * by the 4:30 PM closing time.
             */
            if (finishMinute >
                    SimulationConfig.CLOSING_MINUTE) {
                break;
            }

            Ticket dispatchedTicket =
                    dispatcher.dispatchNextTicket(window);

            if (dispatchedTicket == null) {
                continue;
            }

            Long arrivalMinute =
                    arrivalMinuteByTicket.get(
                            dispatchedTicket.getTicketNumber());

            if (arrivalMinute == null) {
                throw new IllegalStateException(
                        "Missing arrival time for ticket "
                        + dispatchedTicket.getTicketNumber());
            }

            // Record waiting time when service begins.
            statistics.recordWaitingTime(
                    now - arrivalMinute);

            activeDurationByWindow.put(
                    window,
                    serviceMinutes);

            events.add(
                    new EnrollmentCompletionEvent(
                            finishMinute,
                            dispatchedTicket,
                            window));

            LocalTime expectedFinish =
                    config.getStartTime().plusMinutes(
                            finishMinute);

            System.out.printf(
                    "[%s] Window %d STARTED %s | Service: %d min | Expected finish: %s%n",
                    clock.getCurrentTime(),
                    window.getWindowNumber(),
                    dispatchedTicket.getFormattedTicketNumber(),
                    serviceMinutes,
                    expectedFinish);

            if (now < SimulationConfig.MORNING_END_MINUTE
                    && now + serviceMinutes >
                    SimulationConfig.MORNING_END_MINUTE) {

                System.out.println(
                        "       Service will pause for lunch and resume at 1:00 PM.");
            }
        }
    }

    /*
     * Calculates the completion time while excluding
     * the lunch hour from the service duration.
     */
    private long calculateCompletionMinute(
            long startMinute,
            long serviceDuration) {

        long finishMinute = Math.addExact(
                startMinute,
                serviceDuration);

        // If service crosses noon, add the one-hour lunch break.
        if (startMinute <
                SimulationConfig.MORNING_END_MINUTE
                && finishMinute >
                SimulationConfig.MORNING_END_MINUTE) {

            finishMinute = Math.addExact(
                    finishMinute,
                    60);
        }

        return finishMinute;
    }

    public List<EnrollmentRecord> getEnrollmentRecords() {

        return Collections.unmodifiableList(
                enrollmentRecords);
    }

    public List<Ticket> getUnservedTickets() {

        return Collections.unmodifiableList(
                unservedTickets);
    }
}