
package config;

import java.time.LocalTime;

public final class SimulationConfig {

    private final int totalStudents;
    private final double newStudentPercentage;
    private final double regularStudentPercentage;
    private final double irregularStudentPercentage;
    private final double transfereeStudentPercentage;
    private final double missingRequirementsPercentage;
    private final int windowCount;
    private final long arrivalIntervalMinutes;
    private final long serviceDurationMinutes;
    private final LocalTime startTime;

    public SimulationConfig(
            int totalStudents,
            double newStudentPercentage,
            double regularStudentPercentage,
            double irregularStudentPercentage,
            double transfereeStudentPercentage,
            double missingRequirementsPercentage,
            int windowCount,
            long arrivalIntervalMinutes,
            long serviceDurationMinutes,
            LocalTime startTime) {
        double typePercentageTotal = newStudentPercentage
                + regularStudentPercentage
                + irregularStudentPercentage
                + transfereeStudentPercentage;

        if (totalStudents < 0) {
            throw new IllegalArgumentException(
                    "Total students cannot be negative.");
        }
        if (!isPercentage(newStudentPercentage)
                || !isPercentage(regularStudentPercentage)
                || !isPercentage(irregularStudentPercentage)
                || !isPercentage(transfereeStudentPercentage)
                || Math.abs(typePercentageTotal - 100.0) > 0.0001) {
            throw new IllegalArgumentException(
                    "Student type percentages must be between 0 and 100 "
                            + "and total 100.");
        }
        if (!isPercentage(missingRequirementsPercentage)) {
            throw new IllegalArgumentException(
                    "Missing requirements percentage must be between 0 and 100.");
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

        this.totalStudents = totalStudents;
        this.newStudentPercentage = newStudentPercentage;
        this.regularStudentPercentage = regularStudentPercentage;
        this.irregularStudentPercentage = irregularStudentPercentage;
        this.transfereeStudentPercentage = transfereeStudentPercentage;
        this.missingRequirementsPercentage = missingRequirementsPercentage;
        this.windowCount = windowCount;
        this.arrivalIntervalMinutes = arrivalIntervalMinutes;
        this.serviceDurationMinutes = serviceDurationMinutes;
        this.startTime = startTime;
    }

    private static boolean isPercentage(double value) {
        return Double.isFinite(value) && value >= 0.0 && value <= 100.0;
    }

    public int getTotalStudents() {
        return totalStudents;
    }

    public double getNewStudentPercentage() {
        return newStudentPercentage;
    }

    public double getRegularStudentPercentage() {
        return regularStudentPercentage;
    }

    public double getIrregularStudentPercentage() {
        return irregularStudentPercentage;
    }

    public double getTransfereeStudentPercentage() {
        return transfereeStudentPercentage;
    }

    public double getMissingRequirementsPercentage() {
        return missingRequirementsPercentage;
    }

    public int getWindowCount() {
        return windowCount;
    }

    public long getArrivalIntervalMinutes() {
        return arrivalIntervalMinutes;
    }

    public long getServiceDurationMinutes() {
        return serviceDurationMinutes;
    }

    public LocalTime getStartTime() {
        return startTime;
    }
}
