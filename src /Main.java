import java.util.List;
import model.*;
import service.EnrollmentService;
import service.TicketMachine;
import utils.StudentGenerator;

public class Main {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("   ADNU CCS ENROLLMENT SIMULATOR");
        System.out.println("       ENROLLMENT SERVICE TEST");
        System.out.println("====================================\n");

        // 1. Generate students
        StudentGenerator generator = new StudentGenerator(12345);

        List<Student> students = generator.generateStudents(
                10,     // Total students
                30,     // New students %
                40,     // Regular students %
                20,     // Irregular students %
                10,     // Transferee students %
                20      // Missing requirements %
        );

        System.out.println("Students generated: " + students.size());

        // 2. Initialize services
        TicketMachine ticketMachine = new TicketMachine();
        EnrollmentService enrollmentService = new EnrollmentService();

        // 3. Initialize counters
        int completed = 0;
        int incomplete = 0;
        int unsuccessful = 0;

        // 4. Process every student
        System.out.println("\n========== ENROLLMENT RESULTS ==========\n");

        for (Student student : students) {

            // Issue ticket
            Ticket ticket = ticketMachine.issueTicket(student);

            System.out.println("------------------------------------");
            System.out.println(ticket);

            // Process enrollment
            EnrollmentRecord record =
                    enrollmentService.process(ticket);

            System.out.println("\nENROLLMENT RESULT:");
            System.out.println(record);

            // Update statistics
            switch (record.getStatus()) {

                case COMPLETED:
                    completed++;
                    break;

                case INCOMPLETE:
                    incomplete++;
                    break;

                case UNSUCCESSFUL:
                    unsuccessful++;
                    break;
            }
        }

        // 5. Display summary
        System.out.println("\n====================================");
        System.out.println("         ENROLLMENT SUMMARY");
        System.out.println("====================================");

        System.out.println("Total students: " + students.size());
        System.out.println("Successfully enrolled: " + completed);
        System.out.println("Missing requirements: " + incomplete);
        System.out.println("Academically ineligible: " + unsuccessful);

        System.out.println("------------------------------------");
        System.out.println("Total processed: "
                + (completed + incomplete + unsuccessful));

        System.out.println("\n====================================");
        System.out.println("          TEST COMPLETED");
        System.out.println("====================================");
    }
}