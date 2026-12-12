
package model;

public class RegularStudent extends Student {

    public RegularStudent(
            String studentId,
            String fullName,
            AcademicStatus academicStatus) {

        super(
            studentId,
            fullName,
            StudentType.REGULAR,
            academicStatus
        );
    }

    @Override
    public String getStudentClassification() {
        return "Regular Student";
    }
}
