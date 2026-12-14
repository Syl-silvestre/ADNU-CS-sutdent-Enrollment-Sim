package engine;

import config.SimulationConfig;
import java.time.LocalTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import model.EnrollmentRecord.EnrollmentStatus;

public final class StatisticsCollector {

    private final long totalStudents;
    private final long totalMissingRequirementsStudents;

    private long arrivedStudents;
    private long successfulEnrollments;
    private long incompleteEnrollments;
    private long academicallyUnsuccessfulEnrollments;
    private long unservedStudents;
    private long notArrivedStudents;

    private long totalWaitingMinutes;
    private long studentsWithWaitingTimes;

    // Simulation time tracking
    private LocalTime simulationStartTime;
    private LocalTime scheduledClosingTime;
    private LocalTime actualFinishTime;

    private final Map<Integer, Long> windowBusyMinutes =
            new HashMap<>();

    public StatisticsCollector(
            long totalStudents,
            long totalMissingRequirementsStudents) {

        if (totalStudents < 0) {
            throw new IllegalArgumentException(
                    "Total students cannot be negative.");
        }

        if (totalMissingRequirementsStudents < 0
                || totalMissingRequirementsStudents > totalStudents) {

            throw new IllegalArgumentException(
                    "Missing-requirements count must be between 0 and total students.");
        }

        this.totalStudents = totalStudents;
        this.totalMissingRequirementsStudents =
                totalMissingRequirementsStudents;
    }

    // TIME TRACKING

    public void setSimulationStartTime(LocalTime time) {
        this.simulationStartTime = time;
    }

    public void setScheduledClosingTime(LocalTime time) {
        this.scheduledClosingTime = time;
    }

    public void setActualFinishTime(LocalTime time) {
        this.actualFinishTime = time;
    }

    public LocalTime getSimulationStartTime() {
        return simulationStartTime;
    }

    public LocalTime getScheduledClosingTime() {
        return scheduledClosingTime;
    }

    public LocalTime getActualFinishTime() {
        return actualFinishTime;
    }

    // STUDENT STATISTICS

    public void recordStudentArrival() {
        arrivedStudents = Math.incrementExact(arrivedStudents);
    }

    public void recordEnrollment(EnrollmentStatus status) {

        if (status == null) {
            throw new IllegalArgumentException(
                    "Status cannot be null.");
        }

        switch (status) {

            case COMPLETED:
                successfulEnrollments =
                        Math.incrementExact(successfulEnrollments);
                break;

            case INCOMPLETE:
                incompleteEnrollments =
                        Math.incrementExact(incompleteEnrollments);
                break;

            case UNSUCCESSFUL:
                academicallyUnsuccessfulEnrollments =
                        Math.incrementExact(
                                academicallyUnsuccessfulEnrollments);
                break;

            default:
                throw new IllegalStateException(
                        "Unknown enrollment status.");
        }
    }

    // Compatibility overload for older code.
    public void recordEnrollment(boolean successful) {

        recordEnrollment(
                successful
                        ? EnrollmentStatus.COMPLETED
                        : EnrollmentStatus.UNSUCCESSFUL
        );
    }

    public void recordWaitingTime(long minutes) {

        if (minutes < 0) {
            throw new IllegalArgumentException(
                    "Waiting time cannot be negative.");
        }

        totalWaitingMinutes =
                Math.addExact(totalWaitingMinutes, minutes);

        studentsWithWaitingTimes =
                Math.incrementExact(studentsWithWaitingTimes);
    }

    public void recordWindowBusyTime(
            int windowNumber,
            long minutes) {

        if (windowNumber < 1 || minutes < 0) {
            throw new IllegalArgumentException(
                    "Invalid window or duration.");
        }

        windowBusyMinutes.merge(
                windowNumber,
                minutes,
                Math::addExact
        );
    }

    public void setUnservedStudents(long count) {

        if (count < 0) {
            throw new IllegalArgumentException(
                    "Unserved count cannot be negative.");
        }

        unservedStudents = count;
    }

    public void setNotArrivedStudents(long count) {

        if (count < 0) {
            throw new IllegalArgumentException(
                    "Not-arrived count cannot be negative.");
        }

        notArrivedStudents = count;
    }

    // GETTERS

    public long getTotalStudents() {
        return totalStudents;
    }

    public long getTotalMissingRequirementsStudents() {
        return totalMissingRequirementsStudents;
    }

    public long getArrivedStudents() {
        return arrivedStudents;
    }

    public long getSuccessfulEnrollments() {
        return successfulEnrollments;
    }

    public long getIncompleteEnrollments() {
        return incompleteEnrollments;
    }

    public long getAcademicallyUnsuccessfulEnrollments() {
        return academicallyUnsuccessfulEnrollments;
    }

    public long getUnsuccessfulEnrollments() {
        return incompleteEnrollments
                + academicallyUnsuccessfulEnrollments;
    }

    public long getUnservedStudents() {
        return unservedStudents;
    }

    public long getNotArrivedStudents() {
        return notArrivedStudents;
    }

    public double getAverageWaitingTime() {

        return studentsWithWaitingTimes == 0
                ? 0.0
                : (double) totalWaitingMinutes
                / studentsWithWaitingTimes;
    }

    public long getWindowBusyMinutes(int windowNumber) {

        return windowBusyMinutes.getOrDefault(
                windowNumber, 0L);
    }

    public double getWindowUtilization(int windowNumber) {

        return 100.0 * getWindowBusyMinutes(windowNumber)
                / SimulationConfig.TOTAL_OPERATING_MINUTES;
    }

    public Map<Integer, Long> getWindowBusyMinutes() {

        return Collections.unmodifiableMap(
                windowBusyMinutes);
    }
}