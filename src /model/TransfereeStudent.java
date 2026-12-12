
package model;

public class TransfereeStudent extends Student {

    public TransfereeStudent(
            String studentId,
            String fullName,
            AcademicStatus academicStatus) {

        super(
            studentId,
            fullName,
            StudentType.TRANSFEREE,
            academicStatus
        );
    }

    @Override
    public String getStudentClassification() {
        return "Transferee Student";
    }
}
