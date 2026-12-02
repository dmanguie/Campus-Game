package com.campusgame.school;

import java.awt.*;

/**
 * SCHOOL HUD RENDERER (school/SchoolHudRenderer.java)
 * Draws the CIT-U student schedule, time, stats, and bell notifications.
 */
public class SchoolHudRenderer {

    private static final Color PANEL_BG  = new Color(18, 22, 30, 200);
    private static final Color BORDER    = new Color(255, 204, 51, 180); // CIT-U gold
    private static final Color GOLD      = new Color(255, 214, 70);
    private static final Color GREEN     = new Color(90, 220, 120);
    private static final Color AMBER     = new Color(255, 175, 60);
    private static final Color RED       = new Color(235, 85, 85);

    private final SchoolSchedule schedule;
    private final StudentState   student;

    public SchoolHudRenderer(SchoolSchedule schedule, StudentState student) {
        this.schedule = schedule;
        this.student  = student;
    }

    public void draw(Graphics2D g, int screenW, int screenH) {
        // 1. Bottom-left Student & Schedule Card
        int w = 310;
        int h = 86;
        int x = 14;
        int y = screenH - h - 14;

        g.setColor(PANEL_BG);
        g.fillRoundRect(x, y, w, h, 10, 10);
        g.setColor(BORDER);
        g.setStroke(new BasicStroke(1.5f));
        g.drawRoundRect(x, y, w, h, 10, 10);
        g.setStroke(new BasicStroke(1f));

        // Header: Day + Time
        g.setFont(new Font("Consolas", Font.BOLD, 13));
        g.setColor(GOLD);
        g.drawString("CIT-U  •  DAY " + student.getDay() + "  •  " + schedule.getFormattedTime(),
                x + 12, y + 20);

        // Current period
        SchoolSchedule.ClassPeriod period = schedule.getCurrentPeriod();
        g.setFont(new Font("SansSerif", Font.BOLD, 12));
        g.setColor(Color.WHITE);
        if (period != null) {
            boolean done = student.hasAttendedPeriod(period.id);
            String status = done ? " [DONE]" : "";
            g.drawString(period.title + ": " + period.subject + status, x + 12, y + 39);
            g.setFont(new Font("SansSerif", Font.PLAIN, 11));
            g.setColor(new Color(180, 210, 240));
            g.drawString("Location: " + period.buildingName + "  (Press [E] at door)", x + 12, y + 55);
        } else {
            g.drawString("After School — Free Exploration", x + 12, y + 39);
        }

        // Stats row: Energy, Grade, Allowance
        g.setFont(new Font("Consolas", Font.BOLD, 11));
        int energy = student.getEnergy();
        g.setColor(energy >= 50 ? GREEN : (energy >= 20 ? AMBER : RED));
        g.drawString("ENG: " + energy + "%", x + 12, y + 74);

        g.setColor(new Color(130, 210, 255));
        g.drawString(String.format("GRADE: %.1f%%", student.getGradePercent()), x + 102, y + 74);

        g.setColor(GOLD);
        g.drawString("₱" + student.getAllowance(), x + 220, y + 74);

        // 2. Top-center Bell / Reward Banner
        String banner = student.getBannerText();
        if (banner != null && !banner.isEmpty()) {
            g.setFont(new Font("SansSerif", Font.BOLD, 12));
            FontMetrics fm = g.getFontMetrics();
            int bw = fm.stringWidth(banner) + 28;
            int bx = (screenW - bw) / 2;
            int by = 46;

            g.setColor(new Color(18, 22, 30, 220));
            g.fillRoundRect(bx, by, bw, 28, 8, 8);
            g.setColor(GOLD);
            g.drawRoundRect(bx, by, bw, 28, 8, 8);
            g.setColor(Color.WHITE);
            g.drawString(banner, bx + 14, by + 18);
        }
    }
}
