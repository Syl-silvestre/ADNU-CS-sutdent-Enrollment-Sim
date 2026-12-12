
package model;

public abstract class Student {

    private String studentId;
    private String fullName;
    private StudentType studentType;
    private AcademicStatus academicStatus;

    public Student(
            String studentId,
            String fullName,
            StudentType studentType,
            AcademicStatus academicStatus) {

        if (studentId == null || studentId.isBlank()) {
            throw new IllegalArgumentException("Student ID cannot be empty.");
        }

        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Student name cannot be empty.");
        }

        if (studentType == null) {
            throw new IllegalArgumentException("Student type cannot be null.");
        }

        if (academicStatus == null) {
            throw new IllegalArgumentException("Academic status cannot be null.");
        }

        this.studentId = studentId;
        this.fullName = fullName;
        this.studentType = studentType;
        this.academicStatus = academicStatus;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getFullName() {
        return fullName;
    }

    public StudentType getStudentType() {
        return studentType;
    }

    public AcademicStatus getAcademicStatus() {
        return academicStatus;
    }

    public void setAcademicStatus(AcademicStatus academicStatus) {
        if (academicStatus == null) {
            throw new IllegalArgumentException(
                "Academic status cannot be null."
            );
        }

        this.academicStatus = academicStatus;
    }

    public boolean isEligibleForEnrollment() {
        return academicStatus == AcademicStatus.ELIGIBLE;
    }

    public abstract String getStudentClassification();

    @Override
    public String toString() {
        return "Student ID: " + studentId
                + "\nName: " + fullName
                + "\nClassification: " + studentType
                + "\nAcademic Status: " + academicStatus;
    }
}
