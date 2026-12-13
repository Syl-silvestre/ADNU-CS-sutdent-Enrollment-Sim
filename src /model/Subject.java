package model;

public class Subject {

    private String subjectCode;
    private String subjectName;
    private int units;

    public Subject(String subjectCode, String subjectName, int units) {

        if (subjectCode == null || subjectCode.isBlank()) {
            throw new IllegalArgumentException("Subject code cannot be empty.");
        }

        if (subjectName == null || subjectName.isBlank()) {
            throw new IllegalArgumentException("Subject name cannot be empty.");
        }

        if (units <= 0) {
            throw new IllegalArgumentException("Units must be positive.");
        }

        this.subjectCode = subjectCode;
        this.subjectName = subjectName;
        this.units = units;
    }

    public String getSubjectCode() {
        return subjectCode;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public int getUnits() {
        return units;
    }

    @Override
    public String toString() {
        return subjectCode + " - " + subjectName
                + " (" + units + " units)";
    }
}