package utils;

import java.util.Locale;

public final class SimulationFormatter {

    private SimulationFormatter() {
        // Prevent object creation.
    }

    public static String formatTime(double minutes) {
        if (!Double.isFinite(minutes) || minutes < 0) {
            throw new IllegalArgumentException(
                    "Time must be a finite, non-negative number of minutes.");
        }

        return String.format(Locale.ROOT, "%.2f minutes", minutes);
    }

    public static void printSeparator() {
        System.out.println("----------------------------------");
    }
}   