
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import model.*;
import utils.StudentGenerator;

public class Main {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("   ADNU CCS ENROLLMENT SIMULATOR");
        System.out.println("        MODEL TESTING");
        System.out.println("====================================\n");

        // 1. TEST STUDENT GENERATION
        System.out.println("1. TESTING STUDENT GENERATOR");

        StudentGenerator generator = new StudentGenerator(12345);

        List<Student> students = generator.generateStudents(
                10,     // Total students
                30,     // New students percentage
                40,     // Regular students percentage
                20,     // Irregular students percentage
                10,     // Transferee students percentage
                20      // Missing requirements percentage
        );

        for (Student student : students) {
            System.out.println(student);
            System.out.println("----------------------------");
        }

        System.out.println("Total generated students: "
                + students.size());


        // 2. TEST TICKET GENERATION
        System.out.println("\n2. TESTING TICKET GENERATION");

        Ticket ticket1 = new Ticket(
                1, students.get(0), LocalTime.now()
        );

        Ticket ticket2 = new Ticket(
                2, students.get(1), LocalTime.now()
        );

        System.out.println(ticket1);
        System.out.println(ticket2);


        // 3. TEST SUBJECT AND SECTION
        System.out.println("\n3. TESTING SUBJECT AND SECTION");

        Subject subject1 = new Subject(
                "CSDC200",
                "Human Computer Interaction",
                3
        );

        Subject subject2 = new Subject(
                "CSDC201",
                "Data Structures and Algorithms",
                3
        );

        Section section1 = new Section(
                "BSCS-1A",
                subject1.getSubjectCode(),
                40
        );

        System.out.println(subject1);
        System.out.println(subject2);

        System.out.println("\nSection before enrollment:");
        System.out.println(section1);

        section1.enrollStudent();

        System.out.println("Section after enrollment:");
        System.out.println(section1);

        System.out.println("Available slots: "
                + section1.getAvailableSlots());


        // 4. TEST SERVICE WINDOW
        System.out.println("\n4. TESTING SERVICE WINDOW");

        ServiceWindow window1 = new ServiceWindow(1);

        System.out.println("Window available: "
                + window1.isAvailable());

        window1.startService(ticket1);

        System.out.println("Window available after starting service: "
                + window1.isAvailable());

        System.out.println("Currently serving: "
                + window1.getCurrentStudent().getFullName());

        window1.completeService();

        System.out.println("Window available after completion: "
                + window1.isAvailable());


        // 5. TEST ENROLLMENT RECORD
        System.out.println("\n5. TESTING ENROLLMENT RECORD");

        List<Section> enrolledSections = new ArrayList<>();
        enrolledSections.add(section1);

        EnrollmentRecord record1 = new EnrollmentRecord(
                "ER-0001",
                students.get(0),
                enrolledSections,
                EnrollmentRecord.EnrollmentStatus.COMPLETED,
                "Successfully enrolled.",
                LocalDateTime.now()
        );

        System.out.println(record1);


        // 6. TEST ACADEMIC STATUS
        System.out.println("\n6. TESTING ACADEMIC STATUS");

        for (Student student : students) {
            System.out.println(
                    student.getStudentId()
                    + " | "
                    + student.getAcademicStatus()
                    + " | Eligible: "
                    + student.isEligibleForEnrollment()
            );
        }


        // FINISHED
        System.out.println("\n====================================");
        System.out.println("       ALL TESTS COMPLETED!");
        System.out.println("====================================");
    }
}
