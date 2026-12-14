package config;

import java.time.Duration;
import java.time.LocalTime;

public class SimulationConfig {

    // Student settings
    private int totalStudents;
    private int studentsWithMissingRequirements;

    // Student classification percentages
    private double newStudentPercentage;
    private double regularStudentPercentage;
    private double irregularStudentPercentage;
    private double transfereeStudentPercentage;

    // Service windows
    private int numberOfWindows;

    // Simulation timing
    private long arrivalIntervalMinutes;
    private long serviceDurationMinutes;

    // Operating hours
    private LocalTime morningStart;
    private LocalTime morningEnd;
    private LocalTime afternoonStart;
    private LocalTime afternoonEnd;

    // Random seed
    private long randomSeed;

    // Default constructor
    public SimulationConfig() {
        this(
            100,
            20,
            30.0,
            40.0,
            20.0,
            10.0,
            4,
            5,
            15,
            LocalTime.of(8, 0),
            LocalTime.of(12, 0),
            LocalTime.of(13, 0),
            LocalTime.of(16, 30),
            12345L
        );
    }

    // Parameterized constructor
    public SimulationConfig(
            int totalStudents,
            int studentsWithMissingRequirements,
            double newStudentPercentage,
            double regularStudentPercentage,
            double irregularStudentPercentage,
            double transfereeStudentPercentage,
            int numberOfWindows,
            long arrivalIntervalMinutes,
            long serviceDurationMinutes,
            LocalTime morningStart,
            LocalTime morningEnd,
            LocalTime afternoonStart,
            LocalTime afternoonEnd,
            long randomSeed) {

        validateStudentCounts(
            totalStudents,
            studentsWithMissingRequirements
        );

        validatePercentages(
            newStudentPercentage,
            regularStudentPercentage,
            irregularStudentPercentage,
            transfereeStudentPercentage
        );

        validateWindowCount(numberOfWindows);

        validateTiming(
            arrivalIntervalMinutes,
            serviceDurationMinutes
        );

        validateOperatingHours(
            morningStart,
            morningEnd,
            afternoonStart,
            afternoonEnd
        );

        this.totalStudents = totalStudents;
        this.studentsWithMissingRequirements =
                studentsWithMissingRequirements;

        this.newStudentPercentage = newStudentPercentage;
        this.regularStudentPercentage = regularStudentPercentage;
        this.irregularStudentPercentage = irregularStudentPercentage;
        this.transfereeStudentPercentage = transfereeStudentPercentage;

        this.numberOfWindows = numberOfWindows;

        this.arrivalIntervalMinutes = arrivalIntervalMinutes;
        this.serviceDurationMinutes = serviceDurationMinutes;

        this.morningStart = morningStart;
        this.morningEnd = morningEnd;
        this.afternoonStart = afternoonStart;
        this.afternoonEnd = afternoonEnd;

        this.randomSeed = randomSeed;
    }

    // Validation methods
    private void validateStudentCounts(int total, int missing) {
        if (total <= 0) {
            throw new IllegalArgumentException(
                "Total students must be greater than zero."
            );
        }

        if (missing < 0 || missing > total) {
            throw new IllegalArgumentException(
                "Missing requirements count must be between 0 and total students."
            );
        }
    }

    private void validatePercentages(
            double newPercentage,
            double regularPercentage,
            double irregularPercentage,
            double transfereePercentage) {

        if (!validPercentage(newPercentage)
                || !validPercentage(regularPercentage)
                || !validPercentage(irregularPercentage)
                || !validPercentage(transfereePercentage)) {

            throw new IllegalArgumentException(
                "Student percentages must be between 0 and 100."
            );
        }

        double total = newPercentage
                + regularPercentage
                + irregularPercentage
                + transfereePercentage;

        if (Math.abs(total - 100.0) > 0.0001) {
            throw new IllegalArgumentException(
                "Student percentages must total 100%."
            );
        }
    }

    private boolean validPercentage(double value) {
        return Double.isFinite(value)
                && value >= 0.0
                && value <= 100.0;
    }

    private void validateWindowCount(int count) {
        if (count < 1 || count > 4) {
            throw new IllegalArgumentException(
                "Number of windows must be between 1 and 4."
            );
        }
    }

    private void validateTiming(long arrival, long service) {
        if (arrival < 0) {
            throw new IllegalArgumentException(
                "Arrival interval cannot be negative."
            );
        }

        if (service < 1) {
            throw new IllegalArgumentException(
                "Service duration must be at least one minute."
            );
        }
    }

    private void validateOperatingHours(
            LocalTime morningStart,
            LocalTime morningEnd,
            LocalTime afternoonStart,
            LocalTime afternoonEnd) {

        if (morningStart == null || morningEnd == null
                || afternoonStart == null || afternoonEnd == null) {
            throw new IllegalArgumentException(
                "Operating hours cannot be null."
            );
        }

        if (!morningStart.isBefore(morningEnd)
                || !afternoonStart.isBefore(afternoonEnd)) {
            throw new IllegalArgumentException(
                "Invalid operating hours."
            );
        }

        if (morningEnd.isAfter(afternoonStart)) {
            throw new IllegalArgumentException(
                "Morning session must end before afternoon session."
            );
        }
    }

    // Setters
    public void setTotalStudents(int totalStudents) {
        validateStudentCounts(
            totalStudents,
            studentsWithMissingRequirements
        );

        this.totalStudents = totalStudents;
    }

    public void setStudentsWithMissingRequirements(int count) {
        validateStudentCounts(totalStudents, count);
        this.studentsWithMissingRequirements = count;
    }

    // Getters
    public int getTotalStudents() {
        return totalStudents;
    }

    public int getStudentsWithMissingRequirements() {
        return studentsWithMissingRequirements;
    }

    public int getStudentsWithCompleteRequirements() {
        return totalStudents - studentsWithMissingRequirements;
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

    public int getNumberOfWindows() {
        return numberOfWindows;
    }

    public long getArrivalIntervalMinutes() {
        return arrivalIntervalMinutes;
    }

    public long getServiceDurationMinutes() {
        return serviceDurationMinutes;
    }

    public LocalTime getMorningStart() {
        return morningStart;
    }

    public LocalTime getMorningEnd() {
        return morningEnd;
    }

    public LocalTime getAfternoonStart() {
        return afternoonStart;
    }

    public LocalTime getAfternoonEnd() {
        return afternoonEnd;
    }

    public long getRandomSeed() {
        return randomSeed;
    }

    public long getTotalOperatingMinutes() {
        long morning = Duration.between(
            morningStart, morningEnd
        ).toMinutes();

        long afternoon = Duration.between(
            afternoonStart, afternoonEnd
        ).toMinutes();

        return morning + afternoon;
    }

    @Override
    public String toString() {
        return "\n========== SIMULATION CONFIGURATION =========="
                + "\nTotal Students: " + totalStudents
                + "\nMissing Requirements: "
                + studentsWithMissingRequirements
                + "\nComplete Requirements: "
                + getStudentsWithCompleteRequirements()
                + "\nService Windows: " + numberOfWindows
                + "\n\nStudent Distribution:"
                + "\nNew: " + newStudentPercentage + "%"
                + "\nRegular: " + regularStudentPercentage + "%"
                + "\nIrregular: " + irregularStudentPercentage + "%"
                + "\nTransferee: " + transfereeStudentPercentage + "%"
                + "\n\nArrival Interval: "
                + arrivalIntervalMinutes + " minutes"
                + "\nService Duration: "
                + serviceDurationMinutes + " minutes"
                + "\n\nMorning: " + morningStart + " - " + morningEnd
                + "\nAfternoon: " + afternoonStart + " - " + afternoonEnd
                + "\nOperating Minutes: " + getTotalOperatingMinutes()
                + "\nRandom Seed: " + randomSeed
                + "\n==============================================";
    }
}