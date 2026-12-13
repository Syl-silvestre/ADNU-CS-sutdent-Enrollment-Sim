package model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentRecord {

    public enum EnrollmentStatus {
        COMPLETED,
        INCOMPLETE,
        UNSUCCESSFUL
    }

    private String recordId;
    private Student student;
    private List<Section> enrolledSections;
    private EnrollmentStatus status;
    private String remarks;
    private LocalDateTime recordedAt;

    // Constructor
    public EnrollmentRecord(
            String recordId,
            Student student,
            List<Section> enrolledSections,
            EnrollmentStatus status,
            String remarks,
            LocalDateTime recordedAt) {

        if (recordId == null || recordId.isBlank()) {
            throw new IllegalArgumentException("Record ID cannot be empty.");
        }

        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }

        if (status == null) {
            throw new IllegalArgumentException("Enrollment status cannot be null.");
        }

        if (recordedAt == null) {
            throw new IllegalArgumentException("Recorded date cannot be null.");
        }

        this.recordId = recordId;
        this.student = student;
        this.enrolledSections = enrolledSections == null
                ? new ArrayList<>()
                : new ArrayList<>(enrolledSections);
        this.status = status;
        this.remarks = remarks == null ? "" : remarks;
        this.recordedAt = recordedAt;
    }

    // Getters
    public String getRecordId() {
        return recordId;
    }

    public Student getStudent() {
        return student;
    }

    public List<Section> getEnrolledSections() {
        return new ArrayList<>(enrolledSections);
    }

    public EnrollmentStatus getStatus() {
        return status;
    }

    public String getRemarks() {
        return remarks;
    }

    public LocalDateTime getRecordedAt() {
        return recordedAt;
    }

    // Check if enrollment was successful
    public boolean isCompleted() {
        return status == EnrollmentStatus.COMPLETED;
    }

    // Display enrollment record
    @Override
    public String toString() {
        return "Enrollment Record: " + recordId
                + "\nStudent: " + student.getFullName()
                + "\nStudent ID: " + student.getStudentId()
                + "\nStatus: " + status
                + "\nEnrolled Sections: " + enrolledSections.size()
                + "\nRemarks: " + remarks
                + "\nRecorded At: " + recordedAt;
    }
}