
package model;

public class NewStudent extends Student {

    public NewStudent(
            String studentId,
            String fullName,
            AcademicStatus academicStatus) {

        super(
            studentId,
            fullName,
            StudentType.NEW,
            academicStatus
        );
    }

    @Override
    public String getStudentClassification() {
        return "New Student";
    }
}
