package model;

public class Section {

    private String sectionCode;
    private String subjectCode;
    private int capacity;
    private int enrolledCount;

    public Section(
            String sectionCode,
            String subjectCode,
            int capacity) {

        if (sectionCode == null || sectionCode.isBlank()
                || subjectCode == null || subjectCode.isBlank()) {
            throw new IllegalArgumentException("Section details are required.");
        }

        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }

        this.sectionCode = sectionCode;
        this.subjectCode = subjectCode;
        this.capacity = capacity;
        this.enrolledCount = 0;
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

    public int getEnrolledCount() {
        return enrolledCount;
    }

    public int getAvailableSlots() {
        return capacity - enrolledCount;
    }

    public boolean hasAvailableSlot() {
        return enrolledCount < capacity;
    }

    public boolean enrollStudent() {

        if (!hasAvailableSlot()) {
            return false;
        }

        enrolledCount++;
        return true;
    }

    @Override
    public String toString() {
        return sectionCode + " (" + subjectCode + ")"
                + " - " + enrolledCount + "/" + capacity;
    }
}