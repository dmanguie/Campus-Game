package com.campusgame.school;

import com.campusgame.interaction.Interactable;
import com.campusgame.interaction.InteractionContext;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * CLASS ACTIVITY STATION (school/ClassActivityStation.java)
 * Interactive desk, lab terminal, court, or counter inside a CIT-U building.
 */
public class ClassActivityStation implements Interactable {

    public enum StationType { CLASS, STUDY, SNACK, ADMIN }

    public record QuizQuestion(String prompt, String[] options, int correctIndex) {}

    private final float       worldX;
    private final float       worldZ;
    private final float       radius;
    private final String      label;
    private final StationType type;
    private final int         periodId;
    private final Color       markerColor;

    private final StudentState       student;
    private final SchoolSchedule     schedule;
    private final List<QuizQuestion> questions;

    public ClassActivityStation(float worldX, float worldZ, String label,
                                StationType type, int periodId, Color markerColor,
                                StudentState student, SchoolSchedule schedule,
                                List<QuizQuestion> questions) {
        this.worldX      = worldX;
        this.worldZ      = worldZ;
        this.radius      = 60f;
        this.label       = label;
        this.type        = type;
        this.periodId    = periodId;
        this.markerColor = markerColor;
        this.student     = student;
        this.schedule    = schedule;
        this.questions   = questions != null ? questions : List.of();
    }

    @Override
    public boolean isInRange(float playerX, float playerZ) {
        float dx = playerX - worldX;
        float dz = playerZ - worldZ;
        return (dx * dx + dz * dz) <= (radius * radius);
    }

    @Override
    public String getPromptText() {
        return "Press [E] — " + label;
    }

    @Override
    public void onInteract(InteractionContext ctx) {
        boolean wasPaused = schedule.isPaused();
        schedule.setPaused(true);
        try {
            switch (type) {
                case CLASS -> handleClass();
                case STUDY -> handleStudy();
                case SNACK -> handleSnack();
                case ADMIN -> handleAdmin();
            }
        } finally {
            schedule.setPaused(wasPaused);
        }
    }

    private void handleClass() {
        if (student.getEnergy() < 15) {
            student.setBanner("Too tired! Buy a snack at NGE Lounge or RTL Canteen first.");
            return;
        }
        if (periodId > 0 && student.hasAttendedPeriod(periodId)) {
            student.setBanner("You already completed this class today!");
            return;
        }

        if (questions.isEmpty()) {
            student.recordClassAttendance(periodId, true);
            return;
        }

        QuizQuestion q = questions.get(ThreadLocalRandom.current().nextInt(questions.size()));
        int choice = JOptionPane.showOptionDialog(
                null,
                q.prompt(),
                "CIT-U Class: " + label,
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                q.options(),
                q.options()[0]);

        if (choice < 0) {
            student.setBanner("Class cancelled.");
            return;
        }
        boolean correct = (choice == q.correctIndex());
        student.recordClassAttendance(periodId, correct);
    }

    private void handleStudy() {
        if (student.getEnergy() < 10) {
            student.setBanner("Too tired to study! Grab a snack first.");
            return;
        }
        int res = JOptionPane.showConfirmDialog(
                null,
                "Study at LRAC for +1.5% Grade? (Costs 10 Energy)",
                "LRAC Study Hub",
                JOptionPane.YES_NO_OPTION);
        if (res == JOptionPane.YES_OPTION) {
            student.recordClassAttendance(-1, true);
        }
    }

    private void handleSnack() {
        int res = JOptionPane.showConfirmDialog(
                null,
                "Buy Campus Snack & Coffee for ₱25? (+35 Energy)",
                label,
                JOptionPane.YES_NO_OPTION);
        if (res == JOptionPane.YES_OPTION) {
            student.restoreEnergy(35, 25, "Refreshed! +35 Energy (-₱25)");
        }
    }

    private void handleAdmin() {
        String record = String.format(
                "CIT-U Student Record\n\n"
                + "Day: %d\n"
                + "Current Time: %s\n"
                + "Grade Standing: %.1f%%\n"
                + "Energy: %d / 100\n"
                + "Allowance: ₱%d\n"
                + "Classes Completed: %d",
                student.getDay(),
                schedule.getFormattedTime(),
                student.getGradePercent(),
                student.getEnergy(),
                student.getAllowance(),
                student.getTotalClasses());
        JOptionPane.showMessageDialog(null, record, "CIT-U Registrar", JOptionPane.INFORMATION_MESSAGE);
    }

    @Override public float getWorldX() { return worldX; }
    @Override public float getWorldZ() { return worldZ; }
    public String getLabel()           { return label; }
    public Color  getMarkerColor()     { return markerColor; }
}
