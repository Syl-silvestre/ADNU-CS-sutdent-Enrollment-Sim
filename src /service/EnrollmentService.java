package service;

import model.Student;
import model.Ticket;
import model.EnrollmentRecord;
import model.AcademicStatus;

import java.time.LocalDateTime;

public class EnrollmentService {

    private final RequirementChecker requirementChecker;
    private int recordCounter;

    public EnrollmentService() {
        this.requirementChecker = new RequirementChecker();
        this.recordCounter = 1;
    }

    public EnrollmentRecord process(Ticket ticket) {

        if (ticket == null) {
            throw new IllegalArgumentException(
                    "Ticket cannot be null."
            );
        }

        Student student = ticket.getStudent();

        EnrollmentRecord.EnrollmentStatus status;
        String remarks;

        if (!requirementChecker.hasCompleteRequirements(student)) {

            status = EnrollmentRecord.EnrollmentStatus.INCOMPLETE;
            remarks = "Missing enrollment requirements.";

        } else if (!requirementChecker.isEligibleForEnrollment(student)) {

            status = EnrollmentRecord.EnrollmentStatus.UNSUCCESSFUL;
            remarks = "Student is academically ineligible.";

        } else {

            status = EnrollmentRecord.EnrollmentStatus.COMPLETED;
            remarks = "Successfully enrolled.";
        }

        String recordId = String.format(
                "ER-%04d",
                recordCounter++
        );

        return new EnrollmentRecord(
                recordId,
                student,
                status,
                remarks,
                LocalDateTime.now()
        );
    }

    public RequirementChecker getRequirementChecker() {
        return requirementChecker;
    }
}