package com.campusgame.world.interior;

import com.campusgame.entities.Player;
import com.campusgame.interaction.Interactable;
import com.campusgame.map.data.EntranceData;
import com.campusgame.renderer.Camera;
import com.campusgame.school.ClassActivityStation;
import java.awt.*;

/**
 * INTERIOR RENDERER (world/interior/InteriorRenderer.java)
 *
 * Draw order:
 *   1. Background fill
 *   2. Rooms (floor + walls + label)
 *   3. Player
 *   4. Exit door markers
 *   5. Top HUD strip
 */
public class InteriorRenderer {

    private static final int   WALL_STROKE = 6;
    private static final Color EXIT_GREEN  = new Color(70, 200, 110, 230);
    private static final Color LABEL_BG    = new Color(0, 0, 0, 90);
    private static final Color HUD_BG      = new Color(0, 0, 0, 185);

    public void draw(Graphics2D g, InteriorScene scene, Camera camera,
                     int screenW, int screenH, Player player) {

        // 1. Background fill
        g.setColor(scene.backgroundColor);
        g.fillRect(0, 0, screenW, screenH);

        // 2. Rooms
        for (InteriorRoom room : scene.rooms) drawRoom(g, room, camera);

        // 2.5 Interactive class / activity stations
        for (Interactable st : scene.stations) {
            if (st instanceof ClassActivityStation cas) {
                drawStation(g, cas, camera);
            }
        }

        // 3. Player — drawn between rooms and exit markers so it
        //    appears on top of the floor but under the exit overlay
        if (player != null) {
            int psx = camera.worldToScreenX(player.getCenterX());
            int psy = camera.worldToScreenY(player.getCenterY());
            player.draw(g, psx, psy);
        }

        // 4. Exit door markers
        for (EntranceData exit : scene.exits) drawExit(g, exit, camera);

        // 5. HUD strip
        drawHudStrip(g, scene, screenW);
    }

    private void drawRoom(Graphics2D g, InteriorRoom room, Camera camera) {
        int rx = camera.worldToScreenX(room.x);
        int rz = camera.worldToScreenY(room.z);
        int rw = (int) room.width;
        int rd = (int) room.depth;

        g.setColor(room.floorColor);
        g.fillRect(rx, rz, rw, rd);

        g.setColor(room.wallColor);
        g.setStroke(new BasicStroke(WALL_STROKE,
                BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.drawRect(rx, rz, rw, rd);
        g.setStroke(new BasicStroke(1f));

        g.setFont(new Font("SansSerif", Font.PLAIN, 11));
        FontMetrics fm = g.getFontMetrics();
        int lw = fm.stringWidth(room.displayName);
        int lx = rx + rw / 2 - lw / 2;
        int ly = rz + 18;

        g.setColor(LABEL_BG);
        g.fillRoundRect(lx - 5, ly - 13, lw + 10, 17, 4, 4);
        g.setColor(new Color(50, 40, 30, 200));
        g.drawString(room.displayName, lx, ly);
    }

    private void drawStation(Graphics2D g, ClassActivityStation st, Camera camera) {
        int sx = camera.worldToScreenX(st.getWorldX());
        int sz = camera.worldToScreenY(st.getWorldZ());

        Color c = st.getMarkerColor();
        g.setColor(new Color(c.getRed(), c.getGreen(), c.getBlue(), 75));
        g.fillOval(sx - 24, sz - 24, 48, 48);

        g.setColor(c);
        g.setStroke(new BasicStroke(2f));
        g.drawOval(sx - 24, sz - 24, 48, 48);
        g.fillRoundRect(sx - 10, sz - 10, 20, 20, 5, 5);
        g.setStroke(new BasicStroke(1f));

        g.setFont(new Font("SansSerif", Font.BOLD, 10));
        FontMetrics fm = g.getFontMetrics();
        int lw = fm.stringWidth(st.getLabel());
        g.setColor(new Color(0, 0, 0, 140));
        g.fillRoundRect(sx - lw / 2 - 4, sz - 42, lw + 8, 15, 4, 4);
        g.setColor(Color.WHITE);
        g.drawString(st.getLabel(), sx - lw / 2, sz - 31);
    }

    private void drawExit(Graphics2D g, EntranceData exit, Camera camera) {
        int sx = camera.worldToScreenX(exit.worldX);
        int sz = camera.worldToScreenY(exit.worldZ);

        g.setColor(EXIT_GREEN);
        g.setStroke(new BasicStroke(3f));
        g.drawRect(sx - 18, sz - 6, 36, 24);
        g.setStroke(new BasicStroke(1f));

        g.setColor(new Color(70, 200, 110, 80));
        g.fillRect(sx - 18, sz - 6, 36, 24);

        g.setColor(EXIT_GREEN);
        g.fillOval(sx + 9, sz + 4, 5, 5);

        g.setStroke(new BasicStroke(2.5f));
        g.drawArc(sx - 18, sz - 24, 36, 36, 0, 180);
        g.setStroke(new BasicStroke(1f));

        g.setFont(new Font("SansSerif", Font.BOLD, 10));
        FontMetrics fm = g.getFontMetrics();
        g.setColor(new Color(40, 160, 80));
        g.drawString("EXIT", sx - fm.stringWidth("EXIT") / 2, sz - 28);
    }

    private void drawHudStrip(Graphics2D g, InteriorScene scene, int screenW) {
        g.setColor(HUD_BG);
        g.fillRect(0, 0, screenW, 38);

        g.setFont(new Font("Consolas", Font.BOLD, 13));
        g.setColor(new Color(255, 220, 60));
        g.drawString("[ " + scene.displayName + " ]", 12, 20);

        g.setFont(new Font("SansSerif", Font.PLAIN, 10));
        g.setColor(new Color(140, 215, 140));
        g.drawString("INTERIOR  •  Walk to EXIT door and press [E] to leave", 12, 33);
    }
}