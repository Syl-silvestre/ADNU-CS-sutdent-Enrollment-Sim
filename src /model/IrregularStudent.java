
package model;

public class IrregularStudent extends Student {

    public IrregularStudent(
            String studentId,
            String fullName,
            AcademicStatus academicStatus) {

        super(
            studentId,
            fullName,
            StudentType.IRREGULAR,
            academicStatus
        );
    }

    @Override
    public String getStudentClassification() {
        return "Irregular Student";
    }
}
