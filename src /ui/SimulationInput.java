package ui;

import config.SimulationConfig;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public final class SimulationInput {

    private final Scanner scanner;

    public SimulationInput() {
        this(new Scanner(System.in));
    }

    public SimulationInput(Scanner scanner) {
        if (scanner == null) {
            throw new IllegalArgumentException("Scanner cannot be null.");
        }
        this.scanner = scanner;
    }

    public SimulationConfig getConfiguration() {
        System.out.println("Enter simulation settings:");
        int totalStudents = readInt("Total students: ");
        double newPercentage = readDouble("New students percentage: ");
        double regularPercentage = readDouble("Regular students percentage: ");
        double irregularPercentage = readDouble("Irregular students percentage: ");
        double transfereePercentage = readDouble("Transferee students percentage: ");
        double missingRequirementsPercentage =
                readDouble("Missing requirements percentage: ");
        int windowCount = readInt("Number of service windows (1-4): ");
        long arrivalInterval = readLong("Minutes between student arrivals: ");
        long serviceDuration = readLong("Service duration in minutes: ");
        LocalTime startTime = readTime("Start time (HH:mm): ");

        return new SimulationConfig(
                totalStudents,
                newPercentage,
                regularPercentage,
                irregularPercentage,
                transfereePercentage,
                missingRequirementsPercentage,
                windowCount,
                arrivalInterval,
                serviceDuration,
                startTime);
    }

    private int readInt(String prompt) {
        while (true) {
            String value = readLine(prompt);
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private long readLong(String prompt) {
        while (true) {
            String value = readLine(prompt);
            try {
                return Long.parseLong(value);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            String value = readLine(prompt);
            try {
                double parsed = Double.parseDouble(value);
                if (Double.isFinite(parsed)) {
                    return parsed;
                }
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid number.");
                continue;
            }
            System.out.println("Please enter a finite number.");
        }
    }

    private LocalTime readTime(String prompt) {
        while (true) {
            String value = readLine(prompt);
            try {
                return LocalTime.parse(value);
            } catch (DateTimeParseException exception) {
                System.out.println("Please use 24-hour HH:mm time format.");
            }
        }
    }

    private String readLine(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            throw new IllegalStateException(
                    "Input ended before simulation settings were complete.");
        }
        return scanner.nextLine().trim();
    }
}