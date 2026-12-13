package service;

import engine.StatisticsCollector;
import model.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** Runs the whole enrollment transaction for one student by coordinating other services. */
public class EnrollmentService {
    private final CurriculumService curriculum;
    private final RequirementChecker requirementChecker;
    private final SectionAllocation sectionAllocation;
    private final StatisticsCollector stats;

    public EnrollmentService(CurriculumService curriculum, RequirementChecker requirementChecker,
                             SectionAllocation sectionAllocation, StatisticsCollector stats) {
        this.curriculum = curriculum;
        this.requirementChecker = requirementChecker;
        this.sectionAllocation = sectionAllocation;
        this.stats = stats;
    }

    public void process(Student student) {
        // Requirements checking
        if (!requirementChecker.hasCompleteRequirements(student)) {
            student.setOutcome(EnrollmentOutcome.INCOMPLETE_REQUIREMENTS);
            return;
        }

        List<Section> chosen = new ArrayList<>();
        for (String code : student.getDesiredSubjects()) {
            Subject subject = curriculum.getSubject(code);
            EnrollmentRequest request = new EnrollmentRequest(student, subject);

            // Prerequisites check
            if (!requirementChecker.prerequisitesMet(student, subject)) {
                request.reject(RequestStatus.REJECTED_PREREQUISITE);
            } else {
                // Schedule validation + section allocation
                Optional<Section> section = sectionAllocation.allocate(curriculum.getSections(code), chosen);
                if (section.isPresent()) {
                    chosen.add(section.get());
                    request.accept(section.get());
                } else {
                    request.reject(RequestStatus.REJECTED_NO_SLOT_OR_CONFLICT);
                }
            }
            stats.recordRequest(request);
        }

        // Result compilation
        student.getEnrolledSections().addAll(chosen);
        if (chosen.size() == student.getDesiredSubjects().size()) student.setOutcome(EnrollmentOutcome.ENROLLED);
        else if (!chosen.isEmpty()) student.setOutcome(EnrollmentOutcome.PARTIALLY_ENROLLED);
        else student.setOutcome(EnrollmentOutcome.REJECTED);
    }
}
