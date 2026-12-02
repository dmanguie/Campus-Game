package com.campusgame.school;

import java.util.HashSet;
import java.util.Set;

/**
 * STUDENT STATE (school/StudentState.java)
 * Tracks the player's CIT-U student stats, daily attendance, and notifications.
 */
public class StudentState {

    private int     day          = 1;
    private int     energy       = 100;
    private float   gradePercent = 85.0f;
    private int     allowance    = 150;
    private int     totalClasses = 0;

    private final Set<Integer> attendedPeriodsToday = new HashSet<>();

    private String bannerText  = "Welcome to CIT-U! Head to your first class or explore campus.";
    private float  bannerTimer = 6.0f;

    public void update(float delta) {
        if (bannerTimer > 0f) {
            bannerTimer = Math.max(0f, bannerTimer - delta);
        }
    }

    public void nextDay() {
        day++;
        energy = 100;
        allowance += 100;
        attendedPeriodsToday.clear();
        setBanner("Good morning! Day " + day + " at CIT-U (+₱100 allowance, Energy restored).");
    }

    public boolean hasAttendedPeriod(int periodId) {
        return attendedPeriodsToday.contains(periodId);
    }

    public void recordClassAttendance(int periodId, boolean answeredCorrectly) {
        if (periodId > 0) attendedPeriodsToday.add(periodId);
        totalClasses++;
        energy = Math.max(0, energy - 15);
        if (answeredCorrectly) {
            gradePercent = Math.min(100f, gradePercent + 2.5f);
            allowance += 30;
            setBanner("Class complete! +2.5% Grade, +₱30 Allowance (-15 Energy)");
        } else {
            gradePercent = Math.min(100f, gradePercent + 0.8f);
            setBanner("Class attended! +0.8% Grade (-15 Energy)");
        }
    }

    public void restoreEnergy(int amount, int cost, String message) {
        if (cost > 0 && allowance < cost) {
            setBanner("Not enough allowance (need ₱" + cost + ")!");
            return;
        }
        allowance -= cost;
        energy = Math.min(100, energy + amount);
        setBanner(message);
    }

    public void setBanner(String text) {
        this.bannerText  = text;
        this.bannerTimer = 5.5f;
    }

    public int     getDay()          { return day; }
    public int     getEnergy()       { return energy; }
    public float   getGradePercent() { return gradePercent; }
    public int     getAllowance()    { return allowance; }
    public int     getTotalClasses() { return totalClasses; }
    public String  getBannerText()   { return bannerTimer > 0f ? bannerText : null; }
}
