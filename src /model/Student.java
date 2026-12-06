package model;

public abstract class Student {

    private String studentId;
    private String fullName;
    private AcademicRecord academicRecord;

    public Student(String studentId,
                   String fullName,
                   AcademicRecord academicRecord) {

        this.studentId = studentId;
        this.fullName = fullName;
        this.academicRecord = academicRecord;
    }

    public abstract String getStudentType();

    public String getStudentId() {
        return studentId;
    }

    public String getFullName() {
        return fullName;
    }

    public AcademicRecord getAcademicRecord() {
        return academicRecord;
    }
}
