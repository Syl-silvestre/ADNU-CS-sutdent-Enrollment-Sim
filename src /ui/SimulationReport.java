package ui;

import engine.StatisticsCollector;
import utils.SimulationFormatter;

public class SimulationReport {

    public void display(StatisticsCollector statistics) {

        System.out.println("\nENROLLMENT REPORT");

        SimulationFormatter.printSeparator();

        System.out.println(
            "Total Students: "
            + statistics.getTotalStudents()
        );

        System.out.println(
            "Successful Enrollments: "
            + statistics.getSuccessfulEnrollments()
        );

        System.out.println(
            "Unsuccessful Enrollments: "
            + statistics.getUnsuccessfulEnrollments()
        );

        System.out.println(
            "Average Waiting Time: "
            + SimulationFormatter.formatTime(
                statistics.getAverageWaitingTime()
            )
        );

        SimulationFormatter.printSeparator();
    }
}