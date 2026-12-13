package service;

import model.Student;
import model.Subject;

/** Enrollment validation */
public class RequirementChecker {

    /** Checks if the student has completed all required documents and conditions. */
    public boolean hasCompleteRequirements(Student student) {
        return student.hasCompleteRequirements();
    }

    /** Checks if the student has completed all prerequisites for the subject. */
    public boolean prerequisitesMet(Student student, Subject subject) {
        return student.getRecord().hasCompletedAll(subject.getPrerequisites());
    }
}
