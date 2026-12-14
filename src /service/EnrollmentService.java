package service;

import java.time.LocalDateTime;
import model.EnrollmentRecord;
import model.Student;
import model.Ticket;

public final class EnrollmentService {

    private final RequirementChecker requirementChecker;
    private long nextRecordNumber = 1;

    public EnrollmentService() {
        this(new RequirementChecker());
    }

    public EnrollmentService(RequirementChecker requirementChecker) {

        if (requirementChecker == null) {
            throw new IllegalArgumentException(
                    "Requirement checker cannot be null.");
        }

        this.requirementChecker = requirementChecker;
    }

    public EnrollmentRecord process(
            Ticket ticket,
            LocalDateTime processedAt) {

        if (ticket == null || processedAt == null) {
            throw new IllegalArgumentException(
                    "Ticket and processing time are required.");
        }

        Student student = ticket.getStudent();

        EnrollmentRecord.EnrollmentStatus status;
        String remarks;

        if (!requirementChecker.hasCompleteRequirements(student)) {

            status = EnrollmentRecord.EnrollmentStatus.INCOMPLETE;
            remarks = "Missing enrollment requirements.";

        } else if (!requirementChecker.isEligibleForEnrollment(student)) {

            status = EnrollmentRecord.EnrollmentStatus.UNSUCCESSFUL;
            remarks = "Student is academically ineligible for enrollment.";

        } else {

            status = EnrollmentRecord.EnrollmentStatus.COMPLETED;
            remarks = "Successfully enrolled.";
        }

        String recordId = String.format(
                "ER-%04d",
                nextRecordNumber++);

        return new EnrollmentRecord(
                recordId,
                student,
                status,
                remarks,
                processedAt);
    }

    public RequirementChecker getRequirementChecker() {
        return requirementChecker;
    }
}