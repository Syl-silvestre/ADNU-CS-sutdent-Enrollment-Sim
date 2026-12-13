package service;

import model.Section;
import java.util.List;

/** Detects overlapping schedules between chosen and candidate sections. */
public class ScheduleValidator {

    public boolean hasConflict(Section candidate, List<Section> chosen) {
        for (Section other : chosen) {
            if (candidate.getSchedule().conflictsWith(other.getSchedule())) return true;
        }
        return false;
    }

    public boolean isCompatible(Section candidate, List<Section> chosen) {
        return !hasConflict(candidate, chosen);
    }
}
