package utils;

import model.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class StudentGenerator {

    private final Random random;

    public StudentGenerator(long seed) {
        this.random = new Random(seed);
    }

    public List<Student> generateStudents(
            int totalStudents,
            double newPercentage,
            double regularPercentage,
            double irregularPercentage,
            double transfereePercentage,
            double missingRequirementsPercentage) {

        double totalPercentage =
                newPercentage + regularPercentage
                + irregularPercentage + transfereePercentage;

        if (totalStudents < 0
                || Math.abs(totalPercentage - 100.0) > 0.0001
                || missingRequirementsPercentage < 0
                || missingRequirementsPercentage > 100) {
            throw new IllegalArgumentException(
                    "Invalid student generation settings."
            );
        }

        List<Student> students = new ArrayList<>();

        for (int i = 1; i <= totalStudents; i++) {

            double typeRoll = random.nextDouble() * 100;

            StudentType type;

            if (typeRoll < newPercentage) {
                type = StudentType.NEW;
            } else if (typeRoll < newPercentage + regularPercentage) {
                type = StudentType.REGULAR;
            } else if (typeRoll < newPercentage
                    + regularPercentage + irregularPercentage) {
                type = StudentType.IRREGULAR;
            } else {
                type = StudentType.TRANSFEREE;
            }

            boolean missingRequirements =
                    random.nextDouble() * 100
                    < missingRequirementsPercentage;

            AcademicStatus status = missingRequirements
                    ? AcademicStatus.CONDITIONAL
                    : AcademicStatus.ELIGIBLE;

            String studentId = String.format("2027-%05d", i);
            String name = "Student " + i;

            Student student;

            switch (type) {
                case NEW:
                    student = new NewStudent(
                            studentId, name, status);
                    break;

                case REGULAR:
                    student = new RegularStudent(
                            studentId, name, status);
                    break;

                case IRREGULAR:
                    student = new IrregularStudent(
                            studentId, name, status);
                    break;

                case TRANSFEREE:
                    student = new TransfereeStudent(
                            studentId, name, status);
                    break;

                default:
                    throw new IllegalStateException(
                            "Unknown student type."
                    );
            }

            students.add(student);
        }

        return students;
    }
}