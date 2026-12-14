package model;

public final class Subject {

    private final String subjectCode;
    private final String subjectName;
    private final int units;

    public Subject(String subjectCode, String subjectName, int units) {
        if (subjectCode == null || subjectCode.isBlank()) {
            throw new IllegalArgumentException(
                    "Subject code cannot be empty.");
        }
        if (subjectName == null || subjectName.isBlank()) {
            throw new IllegalArgumentException(
                    "Subject name cannot be empty.");
        }
        if (units < 1) {
            throw new IllegalArgumentException(
                    "Subject units must be at least one.");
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
        return subjectCode + " - " + subjectName + " (" + units + " units)";
    }
}
