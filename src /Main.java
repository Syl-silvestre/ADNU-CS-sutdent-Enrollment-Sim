
import model.*;

public class Main {

    public static void main(String[] args) {

        Student student1 = new NewStudent(
            "2026-0001",
            "Juan Dela Cruz",
            AcademicStatus.ELIGIBLE
        );

        Student student2 = new RegularStudent(
            "2025-0002",
            "Pedro Santos",
            AcademicStatus.ELIGIBLE
        );

        Student student3 = new IrregularStudent(
            "2025-0003",
            "Maria Reyes",
            AcademicStatus.CONDITIONAL
        );

        Student student4 = new TransfereeStudent(
            "2026-0004",
            "Ana Garcia",
            AcademicStatus.ELIGIBLE
        );

        Student[] students = {
            student1,
            student2,
            student3,
            student4
        };

        for (Student student : students) {
            System.out.println(student);
            System.out.println(
                "Classification: "
                + student.getStudentClassification()
            );
            System.out.println(
                "Eligible: "
                + student.isEligibleForEnrollment()
            );
            System.out.println("--------------------");
        }
    }
}

