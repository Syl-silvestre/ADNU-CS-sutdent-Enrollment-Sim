package service;

import model.Student;
import model.AcademicStatus;

public class RequirementChecker {

    public boolean hasCompleteRequirements(Student student) {
        return student != null
                && student.getAcademicStatus() != AcademicStatus.CONDITIONAL;
    }

    public boolean isEligibleForEnrollment(Student student) {
        return student != null
                && student.isEligibleForEnrollment();
    }

    public boolean canProceedWithEnrollment(Student student) {
        return hasCompleteRequirements(student)
                && isEligibleForEnrollment(student);
    }
}