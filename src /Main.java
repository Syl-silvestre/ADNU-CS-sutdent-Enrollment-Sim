import config.SimulationConfig;
import engine.Simulation;
import engine.StatisticsCollector;
import java.util.List;
import model.EnrollmentRecord;
import model.Student;
import model.Ticket;
import ui.SimulationInput;
import utils.StudentGenerator;

public class Main {

    public static void main(String[] args) {

        System.out.println("====================================================");
        System.out.println("       ADNU CCS STUDENT ENROLLMENT SIMULATION");
        System.out.println("          Ateneo de Naga University - BSCS");
        System.out.println("====================================================");

        SimulationConfig config =
                new SimulationInput().getConfiguration();

        System.out.println(
                "\nConfigured missing requirements: "
                + config.getMissingRequirementsPercentage()
                + "%");

        StudentGenerator generator =
                new StudentGenerator(12345L);

        List<Student> students = generator.generateStudents(
                config.getTotalStudents(),
                config.getNewStudentPercentage(),
                config.getRegularStudentPercentage(),
                config.getIrregularStudentPercentage(),
                config.getTransfereeStudentPercentage(),
                config.getMissingRequirementsPercentage()
        );

        System.out.println("\nGenerated " + students.size() + " students.");
        System.out.println("Starting simulation at 8:00 AM...");

        Simulation simulation = new Simulation(students, config);
        StatisticsCollector statistics = simulation.run();

        System.out.println("\nENROLLMENT RECORDS");

        for (EnrollmentRecord record : simulation.getEnrollmentRecords()) {
            System.out.println("----------------------------------------");
            System.out.println(record);
        }

        if (!simulation.getUnservedTickets().isEmpty()) {
            System.out.println("\nUNSERVED TICKETS AT CLOSING");

            for (Ticket ticket : simulation.getUnservedTickets()) {
                System.out.println("----------------------------------------");
                System.out.println(ticket);
            }
        }

        System.out.println("\n================ FINAL REPORT ================");

System.out.println("Simulation Start: "
        + statistics.getSimulationStartTime());

System.out.println("Scheduled Closing: "
        + statistics.getScheduledClosingTime());

System.out.println("Actual Simulation Finish: "
        + statistics.getActualFinishTime());

System.out.println("-----------------------------------------------");

System.out.println("Total students: "
        + statistics.getTotalStudents());

System.out.println("Generated with missing requirements: "
        + statistics.getTotalMissingRequirementsStudents());

System.out.println("Successfully enrolled: "
        + statistics.getSuccessfulEnrollments());

System.out.println("Incomplete: "
        + statistics.getIncompleteEnrollments());

System.out.println("Academically unsuccessful: "
        + statistics.getAcademicallyUnsuccessfulEnrollments());

System.out.println("Unserved: "
        + statistics.getUnservedStudents());

System.out.println("Not arrived: "
        + statistics.getNotArrivedStudents());

System.out.println("================================================");
    }
}