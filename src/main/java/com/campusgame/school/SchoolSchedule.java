package com.campusgame.school;

import java.util.List;

/**
 * SCHOOL SCHEDULE (school/SchoolSchedule.java)
 * Manages the CIT-U in-game clock and daily class periods.
 */
public class SchoolSchedule {

    public static class ClassPeriod {
        public final int    id;
        public final String title;
        public final String subject;
        public final String buildingName;
        public final String targetSceneId;
        public final int    startMinute; // minutes since midnight (e.g. 8*60 = 480)
        public final int    endMinute;

        public ClassPeriod(int id, String title, String subject,
                           String buildingName, String targetSceneId,
                           int startMinute, int endMinute) {
            this.id            = id;
            this.title         = title;
            this.subject       = subject;
            this.buildingName  = buildingName;
            this.targetSceneId = targetSceneId;
            this.startMinute   = startMinute;
            this.endMinute     = endMinute;
        }
    }

    // 1 real second = 2 in-game minutes (45s per 1.5h period)
    private static final float MINUTES_PER_SECOND = 2.0f;
    private static final int   DAY_START_MINUTES  = 7 * 60 + 45;  // 7:45 AM
    private static final int   DAY_END_MINUTES    = 17 * 60;      // 5:00 PM

    private final List<ClassPeriod> periods = List.of(
        new ClassPeriod(1, "Period 1", "CS Programming Lab",
                "NGE Building", "nge_interior", 8 * 60, 9 * 60 + 30),
        new ClassPeriod(2, "Period 2", "Engineering & Design",
                "ACAD Building", "acad_interior", 9 * 60 + 30, 11 * 60),
        new ClassPeriod(3, "Lunch / Study", "Study & Snacks",
                "LRAC / RTL", "library_interior", 11 * 60, 12 * 60 + 30),
        new ClassPeriod(4, "Period 3", "Logic & Circuits",
                "GLE Building", "gle_interior", 12 * 60 + 30, 14 * 60),
        new ClassPeriod(5, "Period 4", "Physical Education",
                "University Gym", "gym_interior", 14 * 60, 15 * 60 + 30),
        new ClassPeriod(6, "Free Period", "Library / Explore",
                "LRAC / Campus", "library_interior", 15 * 60 + 30, DAY_END_MINUTES)
    );

    private float   currentMinutes = DAY_START_MINUTES;
    private boolean paused         = false;
    private int     lastPeriodId   = -1;

    /**
     * Advances the school clock.
     * @return true if a new day started, false otherwise.
     */
    public boolean update(float delta, StudentState student) {
        if (paused) return false;

        currentMinutes += delta * MINUTES_PER_SECOND;
        if (currentMinutes >= DAY_END_MINUTES) {
            startNewDay(student);
            return true;
        }

        ClassPeriod active = getCurrentPeriod();
        if (active != null && active.id != lastPeriodId) {
            lastPeriodId = active.id;
            student.setBanner("BELL: " + active.title + " — " + active.subject
                    + " @ " + active.buildingName);
        }
        return false;
    }

    public void startNewDay(StudentState student) {
        currentMinutes = DAY_START_MINUTES;
        lastPeriodId   = -1;
        student.nextDay();
    }

    public ClassPeriod getCurrentPeriod() {
        int m = (int) currentMinutes;
        for (ClassPeriod p : periods) {
            if (m >= p.startMinute && m < p.endMinute) return p;
        }
        return null;
    }

    public String getFormattedTime() {
        int total = (int) currentMinutes;
        int h24   = (total / 60) % 24;
        int min   = total % 60;
        String ampm = h24 >= 12 ? "PM" : "AM";
        int h12   = h24 % 12;
        if (h12 == 0) h12 = 12;
        return String.format("%02d:%02d %s", h12, min, ampm);
    }

    public void setPaused(boolean paused) { this.paused = paused; }
    public boolean isPaused()             { return paused; }
}
