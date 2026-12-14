package model;

public final class Section {

    private final String sectionCode;
    private final String subjectCode;
    private final int capacity;
    private int enrolledStudents;

    public Section(String sectionCode, String subjectCode, int capacity) {
        if (sectionCode == null || sectionCode.isBlank()) {
            throw new IllegalArgumentException(
                    "Section code cannot be empty.");
        }
        if (subjectCode == null || subjectCode.isBlank()) {
            throw new IllegalArgumentException(
                    "Subject code cannot be empty.");
        }
        if (capacity < 1) {
            throw new IllegalArgumentException(
                    "Section capacity must be at least one.");
        }
        this.sectionCode = sectionCode;
        this.subjectCode = subjectCode;
        this.capacity = capacity;
    }

    public String getSectionCode() {
        return sectionCode;
    }

    public String getSubjectCode() {
        return subjectCode;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getEnrolledStudents() {
        return enrolledStudents;
    }

    public int getAvailableSlots() {
        return capacity - enrolledStudents;
    }

    public boolean enrollStudent() {
        if (enrolledStudents >= capacity) {
            return false;
        }
        enrolledStudents++;
        return true;
    }

    @Override
    public String toString() {
        return "Section " + sectionCode
                + " - Subject: " + subjectCode
                + " - Enrolled: " + enrolledStudents + "/" + capacity
                + " - Available slots: " + getAvailableSlots();
    }
}
