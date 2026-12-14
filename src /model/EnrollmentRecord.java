package model;

import java.time.LocalDateTime;

public class EnrollmentRecord {

    public enum EnrollmentStatus {
        COMPLETED,
        INCOMPLETE,
        UNSUCCESSFUL
    }

    private final String recordId;
    private final Student student;
    private final EnrollmentStatus status;
    private final String remarks;
    private final LocalDateTime recordedAt;

    public EnrollmentRecord(
            String recordId,
            Student student,
            EnrollmentStatus status,
            String remarks,
            LocalDateTime recordedAt) {

        if (recordId == null || recordId.isBlank()) {
            throw new IllegalArgumentException(
                "Record ID cannot be empty."
            );
        }

        if (student == null || status == null || recordedAt == null) {
            throw new IllegalArgumentException(
                "Student, status, and recorded date are required."
            );
        }

        this.recordId = recordId;
        this.student = student;
        this.status = status;
        this.remarks = remarks == null ? "" : remarks;
        this.recordedAt = recordedAt;
    }

    public String getRecordId() {
        return recordId;
    }

    public Student getStudent() {
        return student;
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

    public boolean isCompleted() {
        return status == EnrollmentStatus.COMPLETED;
    }

    @Override
    public String toString() {
        return "Enrollment Record: " + recordId
                + "\nStudent: " + student.getFullName()
                + "\nStudent ID: " + student.getStudentId()
                + "\nStatus: " + status
                + "\nRemarks: " + remarks
                + "\nRecorded At: " + recordedAt;
    }
}