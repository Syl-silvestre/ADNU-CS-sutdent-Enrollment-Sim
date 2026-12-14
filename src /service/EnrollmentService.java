package service;

import model.Ticket;

public final class EnrollmentService {

    private final RequirementChecker requirementChecker;

    public EnrollmentService() {
        this(new RequirementChecker());
    }

    public EnrollmentService(RequirementChecker requirementChecker) {
        if (requirementChecker == null) {
            throw new IllegalArgumentException(
                    "Requirement checker cannot be null.");
        }
        this.requirementChecker = requirementChecker;
    }

    public boolean completeEnrollment(Ticket ticket) {
        if (ticket == null) {
            throw new IllegalArgumentException("Ticket cannot be null.");
        }
        return requirementChecker.isEligible(ticket.getStudent());
    }
}