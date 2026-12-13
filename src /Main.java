
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import model.*;
import service.TicketMachine;
import utils.StudentGenerator;

public class Main {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("   ADNU CCS ENROLLMENT SIMULATOR");
        System.out.println("           MODEL TEST");
        System.out.println("====================================");


        // 1. STUDENT GENERATOR
        System.out.println("\n1. TESTING STUDENT GENERATOR");

        StudentGenerator generator = new StudentGenerator(12345);

        List<Student> students = generator.generateStudents(
                10, 30, 40, 20, 10, 20
        );

        for (Student student : students) {
            System.out.println(student);
            System.out.println("----------------------------");
        }

        System.out.println("Total students generated: " + students.size());


        // 2. ACADEMIC STATUS
        System.out.println("\n2. TESTING ACADEMIC STATUS");

        for (Student student : students) {
            System.out.println(
                    student.getStudentId()
                    + " | " + student.getAcademicStatus()
                    + " | Eligible: "
                    + student.isEligibleForEnrollment()
            );
        }


        // 3. TICKET MACHINE
        System.out.println("\n3. TESTING TICKET MACHINE");

        TicketMachine ticketMachine = new TicketMachine();

        List<Ticket> tickets = new ArrayList<>();

        for (int i = 0; i < 4; i++) {
            Ticket ticket = ticketMachine.issueTicket(students.get(i));
            tickets.add(ticket);

            System.out.println(ticket);
        }

        System.out.println("Next ticket number: "
                + ticketMachine.getNextTicketNumber());


        // 4. SUBJECT AND SECTION
        System.out.println("\n4. TESTING SUBJECT AND SECTION");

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

        System.out.println("Before enrollment: " + section1);

        section1.enrollStudent();

        System.out.println("After enrollment: " + section1);
        System.out.println("Available slots: "
                + section1.getAvailableSlots());


        // 5. TEST ALL FOUR SERVICE WINDOWS
        System.out.println("\n5. TESTING FOUR SERVICE WINDOWS");

        ServiceWindow[] windows = {
                new ServiceWindow(1),
                new ServiceWindow(2),
                new ServiceWindow(3),
                new ServiceWindow(4)
        };

        // Check initial availability
        for (ServiceWindow window : windows) {
            System.out.println(
                    "Window " + window.getWindowNumber()
                    + " available: " + window.isAvailable()
            );
        }

        // Assign one ticket to each window
        for (int i = 0; i < windows.length; i++) {

            boolean started = windows[i].startService(tickets.get(i));

            System.out.println(
                    "Window " + windows[i].getWindowNumber()
                    + " assigned: " + started
            );
        }

        // Display students being served
        for (ServiceWindow window : windows) {
            System.out.println(
                    "Window " + window.getWindowNumber()
                    + " serving: "
                    + window.getCurrentStudent().getFullName()
            );
        }

        // Complete all services
        for (ServiceWindow window : windows) {
            window.completeService();

            System.out.println(
                    "Window " + window.getWindowNumber()
                    + " available after completion: "
                    + window.isAvailable()
            );
        }


        // 6. COMPLETED ENROLLMENT RECORD
        System.out.println("\n6. TESTING COMPLETED ENROLLMENT");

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


        // 7. INCOMPLETE ENROLLMENT RECORD
        System.out.println("\n7. TESTING INCOMPLETE ENROLLMENT");

        EnrollmentRecord record2 = new EnrollmentRecord(
                "ER-0002",
                students.get(1),
                new ArrayList<>(),
                EnrollmentRecord.EnrollmentStatus.INCOMPLETE,
                "Missing enrollment requirements.",
                LocalDateTime.now()
        );

        System.out.println(record2);


        // 8. FINISHED
        System.out.println("\n====================================");
        System.out.println("       ALL MODEL TESTS COMPLETED");
        System.out.println("====================================");
    }
}