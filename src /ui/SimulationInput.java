package ui;

import config.SimulationConfig;
import java.util.Scanner;

public final class SimulationInput {

    private final Scanner scanner;

    public SimulationInput() {
        this(new Scanner(System.in));
    }

    public SimulationInput(Scanner scanner) {
        if (scanner == null) {
            throw new IllegalArgumentException(
                    "Scanner cannot be null.");
        }
        this.scanner = scanner;
    }

    public SimulationConfig getConfiguration() {

        System.out.println("\nEnter simulation settings:");

        int total = readInt("Total students: ");

        double newPct =
                readDouble("New students percentage: ");

        double regularPct =
                readDouble("Regular students percentage: ");

        double irregularPct =
                readDouble("Irregular students percentage: ");

        double transfereePct =
                readDouble("Transferee students percentage: ");

        double missingPct =
                readDouble("Missing requirements percentage: ");

        int windows =
                readInt("Number of service windows (1-4): ");

        long arrivalInterval =
                readLong("Minutes between student arrivals: ");

        System.out.println(
                "Fixed service duration: "
                + SimulationConfig.SERVICE_DURATION_MINUTES
                + " minutes per student.");

        return new SimulationConfig(
                total,
                newPct,
                regularPct,
                irregularPct,
                transfereePct,
                missingPct,
                windows,
                arrivalInterval
        );
    }

    private int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readLine(prompt));
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private long readLong(String prompt) {
        while (true) {
            try {
                return Long.parseLong(readLine(prompt));
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            try {
                double value = Double.parseDouble(readLine(prompt));

                if (Double.isFinite(value)) {
                    return value;
                }
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            System.out.println("Please enter a finite number.");
        }
    }

    private String readLine(String prompt) {
        System.out.print(prompt);

        if (!scanner.hasNextLine()) {
            throw new IllegalStateException(
                    "Input ended before settings were complete.");
        }

        return scanner.nextLine().trim();
    }
}