import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import model.*;
import utils.StudentGenerator;

public class Main {

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println(" ADNU CS ENROLLMENT SIMULATION");
        System.out.println("==================================\n");

        // 1. Generate sample students
        StudentGenerator generator = new StudentGenerator(12345);

        List<Student> students = generator.generateStudents(
                10,     // Total students
                30,     // New students %
                40,     // Regular students %
                20,     // Irregular students %
                10,     // Transferee students %
                20      // Missing requirements %
        );

        System.out.println("STUDENT GENERATION");
        System.out.println("------------------");
        System.out.println("Total students generated: " + students.size());

        for (Student student : students) {
            System.out.println("\n" + student);
        }

        // 2. Issue a ticket to the first student
        Student firstStudent = students.get(0);

        Ticket ticket = new Ticket(
                1,
                firstStudent,
                LocalTime.of(8, 0)
        );

        System.out.println("\n\nTICKET ISSUANCE");
        System.out.println("---------------");
        System.out.println(ticket);

        // 3. Assign the ticket to Window 1
        ServiceWindow window1 = new ServiceWindow(1);

        System.out.println("\n\nSERVICE WINDOW");
        System.out.println("--------------");

        if (window1.startService(ticket)) {
            System.out.println("Ticket successfully assigned!");
            System.out.println(window1);

            System.out.println(
                    "Currently serving: "
                    + window1.getCurrentStudent().getFullName()
            );
        }

        // 4. Complete service
        window1.completeService();

        System.out.println("\nAfter completing service:");
        System.out.println(window1);

        // 5. Create an enrollment record
        EnrollmentRecord record = new EnrollmentRecord(
                "ER-0001",
                firstStudent,
                EnrollmentRecord.EnrollmentStatus.COMPLETED,
                "Successfully enrolled.",
                LocalDateTime.now()
        );

        System.out.println("\n\nENROLLMENT RECORD");
        System.out.println("-----------------");
        System.out.println(record);

        // 6. End test
        System.out.println("\n==================================");
        System.out.println("       TEST COMPLETED");
        System.out.println("==================================");
    }
}