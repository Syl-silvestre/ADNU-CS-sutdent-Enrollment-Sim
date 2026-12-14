package config;

import java.time.LocalTime;

public final class SimulationConfig {

    public static final LocalTime START_TIME = LocalTime.of(8, 0);
    public static final LocalTime LUNCH_START = LocalTime.NOON;
    public static final LocalTime LUNCH_END = LocalTime.of(13, 0);
    public static final LocalTime CLOSING_TIME = LocalTime.of(16, 30);

    public static final long SERVICE_DURATION_MINUTES = 5;

    // Minutes measured from 8:00 AM.
    public static final long MORNING_END_MINUTE = 240;
    public static final long AFTERNOON_START_MINUTE = 300;
    public static final long CLOSING_MINUTE = 510;
    public static final long TOTAL_OPERATING_MINUTES = 450;

    private final int totalStudents;
    private final double newStudentPercentage;
    private final double regularStudentPercentage;
    private final double irregularStudentPercentage;
    private final double transfereeStudentPercentage;
    private final double missingRequirementsPercentage;
    private final int windowCount;
    private final long arrivalIntervalMinutes;

    public SimulationConfig(
            int totalStudents,
            double newStudentPercentage,
            double regularStudentPercentage,
            double irregularStudentPercentage,
            double transfereeStudentPercentage,
            double missingRequirementsPercentage,
            int windowCount,
            long arrivalIntervalMinutes) {

        double typeTotal =
                newStudentPercentage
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
                || Math.abs(typeTotal - 100.0) > 0.0001) {

            throw new IllegalArgumentException(
                    "Student type percentages must be between 0 and 100 and total 100.");
        }

        if (!isPercentage(missingRequirementsPercentage)) {
            throw new IllegalArgumentException(
                    "Missing requirements percentage must be between 0 and 100.");
        }

        if (windowCount < 1 || windowCount > 4) {
            throw new IllegalArgumentException(
                    "Window count must be between 1 and 4.");
        }

        if (arrivalIntervalMinutes < 1) {
            throw new IllegalArgumentException(
                    "Arrival interval must be at least one minute.");
        }

        this.totalStudents = totalStudents;
        this.newStudentPercentage = newStudentPercentage;
        this.regularStudentPercentage = regularStudentPercentage;
        this.irregularStudentPercentage = irregularStudentPercentage;
        this.transfereeStudentPercentage = transfereeStudentPercentage;
        this.missingRequirementsPercentage = missingRequirementsPercentage;
        this.windowCount = windowCount;
        this.arrivalIntervalMinutes = arrivalIntervalMinutes;
    }

    private static boolean isPercentage(double value) {
        return Double.isFinite(value)
                && value >= 0.0
                && value <= 100.0;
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

    public LocalTime getStartTime() {
        return START_TIME;
    }

    public LocalTime getLunchStart() {
        return LUNCH_START;
    }

    public LocalTime getLunchEnd() {
        return LUNCH_END;
    }

    public LocalTime getClosingTime() {
        return CLOSING_TIME;
    }
}