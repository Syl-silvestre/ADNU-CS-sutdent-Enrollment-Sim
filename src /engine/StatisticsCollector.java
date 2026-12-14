package engine;

public final class StatisticsCollector {

    private long totalStudents;
    private long successfulEnrollments;
    private long unsuccessfulEnrollments;
    private long totalWaitingMinutes;
    private long studentsWithWaitingTimes;

    public void recordStudentArrival() {
        totalStudents = Math.incrementExact(totalStudents);
    }

    public void recordEnrollment(boolean successful) {
        if (successful) {
            successfulEnrollments = Math.incrementExact(
                    successfulEnrollments);
        } else {
            unsuccessfulEnrollments = Math.incrementExact(
                    unsuccessfulEnrollments);
        }
    }

    public void recordWaitingTime(long waitingMinutes) {
        if (waitingMinutes < 0) {
            throw new IllegalArgumentException(
                    "Waiting time cannot be negative.");
        }
        totalWaitingMinutes = Math.addExact(
                totalWaitingMinutes, waitingMinutes);
        studentsWithWaitingTimes = Math.incrementExact(
                studentsWithWaitingTimes);
    }

    public long getTotalStudents() {
        return totalStudents;
    }

    public long getSuccessfulEnrollments() {
        return successfulEnrollments;
    }

    public long getUnsuccessfulEnrollments() {
        return unsuccessfulEnrollments;
    }

    public double getAverageWaitingTime() {
        return studentsWithWaitingTimes == 0
                ? 0.0
                : (double) totalWaitingMinutes / studentsWithWaitingTimes;
    }
}