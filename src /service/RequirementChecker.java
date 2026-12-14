package service;

import model.Student;

public final class RequirementChecker {

    public boolean isEligible(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }
        return student.isEligibleForEnrollment();
    }
}