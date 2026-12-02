package com.campusgame.world.interior;

import com.campusgame.map.data.EntranceData;
import com.campusgame.school.ClassActivityStation;
import com.campusgame.school.ClassActivityStation.QuizQuestion;
import com.campusgame.school.ClassActivityStation.StationType;
import com.campusgame.school.SchoolSchedule;
import com.campusgame.school.StudentState;
import java.awt.*;
import java.util.*;
import java.util.List;

/**
 * INTERIOR SCENE REGISTRY (world/interior/InteriorSceneRegistry.java)
 * Holds all hand-built interior scenes.
 * The editor scene picker (C key) reads getSceneIds() to list options.
 * InteriorManager calls get(sceneId) to load a scene on entry.
 */
public class InteriorSceneRegistry {

    private final Map<String, InteriorScene> scenes = new HashMap<>();

    public InteriorSceneRegistry() {
        register(buildLibrary());
        register(buildMainHall());
        register(buildGym());
        register(buildSalBldg());
        register(buildNgeBldg());
        register(buildGleBldg());
        register(buildAcadBldg());
        register(buildElemBldg());
    }

    public void          register(InteriorScene s) { scenes.put(s.id, s); }
    public InteriorScene get(String id)            { return scenes.get(id); }
    public boolean       has(String id)            { return scenes.containsKey(id); }
    public Collection<InteriorScene> all()         { return scenes.values(); }

    public List<String> getSceneIds() {
        List<String> ids = new ArrayList<>(scenes.keySet());
        ids.sort(String::compareTo);
        return ids;
    }

    /** Populates interactive class, study, snack, and admin stations in all interiors. */
    public void registerSchoolStations(StudentState student, SchoolSchedule schedule) {
        InteriorScene nge = get("nge_interior");
        if (nge != null) {
            nge.addStation(new ClassActivityStation(255f, 165f, "CS Programming Class",
                    StationType.CLASS, 1, new Color(52, 152, 219), student, schedule, List.of(
                        new QuizQuestion("In Java, which keyword is used to inherit a class?",
                                new String[]{"implements", "extends", "inherits", "super"}, 1),
                        new QuizQuestion("What is the time complexity of binary search on a sorted array?",
                                new String[]{"O(n)", "O(log n)", "O(n^2)", "O(1)"}, 1)
                    )));
            nge.addStation(new ClassActivityStation(705f, 420f, "NGE Canteen / Snack",
                    StationType.SNACK, -1, new Color(230, 126, 34), student, schedule, null));
        }

        InteriorScene acad = get("acad_interior");
        if (acad != null) {
            acad.addStation(new ClassActivityStation(675f, 165f, "Engineering & Design Class",
                    StationType.CLASS, 2, new Color(41, 128, 185), student, schedule, List.of(
                        new QuizQuestion("According to Ohm's Law, Voltage (V) equals:",
                                new String[]{"I / R", "I * R", "R / I", "P * I"}, 1),
                        new QuizQuestion("Which polygon has 6 sides?",
                                new String[]{"Pentagon", "Hexagon", "Heptagon", "Octagon"}, 1)
                    )));
        }

        InteriorScene gle = get("gle_interior");
        if (gle != null) {
            gle.addStation(new ClassActivityStation(255f, 420f, "Logic & Circuits Class",
                    StationType.CLASS, 4, new Color(22, 160, 133), student, schedule, List.of(
                        new QuizQuestion("What is the output of an AND gate if inputs are 1 and 0?",
                                new String[]{"1", "0", "Undefined", "2"}, 1),
                        new QuizQuestion("What is 1010 in binary converted to decimal?",
                                new String[]{"8", "10", "12", "14"}, 1)
                    )));
        }

        InteriorScene gym = get("gym_interior");
        if (gym != null) {
            gym.addStation(new ClassActivityStation(460f, 250f, "P.E. Basketball / Fitness",
                    StationType.CLASS, 5, new Color(142, 68, 173), student, schedule, List.of(
                        new QuizQuestion("How many players per team are on a standard basketball court?",
                                new String[]{"4", "5", "6", "7"}, 1),
                        new QuizQuestion("Why is warming up important before P.E.?",
                                new String[]{"Prevents injury", "Skips class", "Lowers stamina", "None"}, 0)
                    )));
        }

        InteriorScene lib = get("library_interior");
        if (lib != null) {
            lib.addStation(new ClassActivityStation(420f, 180f, "LRAC Study Hub",
                    StationType.STUDY, -1, new Color(231, 76, 60), student, schedule, null));
        }

        InteriorScene rtl = get("main_hall_interior");
        if (rtl != null) {
            rtl.addStation(new ClassActivityStation(270f, 375f, "Registrar (Student Record)",
                    StationType.ADMIN, -1, new Color(211, 84, 0), student, schedule, null));
            rtl.addStation(new ClassActivityStation(670f, 375f, "RTL Canteen Counter",
                    StationType.SNACK, -1, new Color(230, 126, 34), student, schedule, null));
        }

        InteriorScene sal = get("sal_interior");
        if (sal != null) {
            sal.addStation(new ClassActivityStation(220f, 290f, "General Science Class",
                    StationType.CLASS, -1, new Color(46, 204, 113), student, schedule, List.of(
                        new QuizQuestion("What is the chemical symbol for Water?",
                                new String[]{"CO2", "H2O", "O2", "NaCl"}, 1)
                    )));
        }

        InteriorScene elem = get("elem_interior");
        if (elem != null) {
            elem.addStation(new ClassActivityStation(235f, 150f, "Elementary Quiz Station",
                    StationType.CLASS, -1, new Color(46, 204, 113), student, schedule, List.of(
                        new QuizQuestion("What is 12 x 8?",
                                new String[]{"84", "96", "108", "92"}, 1)
                    )));
        }
    }

    // ── Scene builders ────────────────────────────────────────────────

    private InteriorScene buildLibrary() {
        InteriorScene s = new InteriorScene("library_interior", "LRAC — University Library",
                840f, 620f, new Color(212, 202, 186));
        s.defaultSpawnX = 420f; s.defaultSpawnZ = 545f;
        s.addRoom(new InteriorRoom("reading_hall", "Main Reading Hall",
                40, 40, 760, 280, new Color(218, 208, 192), new Color(105, 85, 65)));
        s.addRoom(new InteriorRoom("reference", "Reference Section",
                40, 345, 360, 190, new Color(205, 196, 182), new Color(105, 85, 65)));
        s.addRoom(new InteriorRoom("periodicals", "Periodicals",
                440, 345, 360, 190, new Color(205, 196, 182), new Color(105, 85, 65)));
        EntranceData exit = new EntranceData("library_exit", "University Library",
                "University Library", 420f, 570f, null, 0, 0, 0, 0);
        exit.triggerRadius = 50f;
        s.addExit(exit);
        return s;
    }

    private InteriorScene buildMainHall() {
        InteriorScene s = new InteriorScene("main_hall_interior", "RTL Main Building",
                1020f, 720f, new Color(218, 212, 200));
        s.defaultSpawnX = 510f; s.defaultSpawnZ = 635f;
        s.addRoom(new InteriorRoom("lobby", "Lobby",
                80, 40, 860, 210, new Color(228, 222, 210), new Color(115, 95, 75)));
        s.addRoom(new InteriorRoom("registrar", "Registrar's Office",
                80, 270, 380, 210, new Color(210, 204, 194), new Color(115, 95, 75)));
        s.addRoom(new InteriorRoom("cashier", "Cashier",
                480, 270, 380, 210, new Color(210, 204, 194), new Color(115, 95, 75)));
        s.addRoom(new InteriorRoom("corridor", "Main Corridor",
                80, 500, 860, 160, new Color(200, 194, 184), new Color(115, 95, 75)));
        EntranceData exit = new EntranceData("main_hall_exit", "Main Administration Hall",
                "Main Hall", 510f, 660f, null, 0, 0, 0, 0);
        exit.triggerRadius = 60f;
        s.addExit(exit);
        return s;
    }

    private InteriorScene buildGym() {
        InteriorScene s = new InteriorScene("gym_interior", "Sports Complex",
                920f, 720f, new Color(172, 205, 172));
        s.defaultSpawnX = 460f; s.defaultSpawnZ = 630f;
        s.addRoom(new InteriorRoom("basketball_court", "Basketball Court",
                60, 40, 800, 420, new Color(188, 158, 118), new Color(75, 55, 35)));
        s.addRoom(new InteriorRoom("locker_m", "Men's Locker Room",
                60, 480, 370, 190, new Color(168, 184, 168), new Color(75, 95, 75)));
        s.addRoom(new InteriorRoom("locker_f", "Women's Locker Room",
                490, 480, 370, 190, new Color(168, 184, 168), new Color(75, 95, 75)));
        EntranceData exit = new EntranceData("gym_exit", "Sports Complex",
                "Sports Complex", 460f, 660f, null, 0, 0, 0, 0);
        exit.triggerRadius = 55f;
        s.addExit(exit);
        return s;
    }

    private InteriorScene buildSalBldg() {
        InteriorScene s = new InteriorScene("sal_interior", "SAL Building",
                880f, 700f, new Color(210, 205, 195));
        s.defaultSpawnX = 440f; s.defaultSpawnZ = 620f;
        s.addRoom(new InteriorRoom("hallway_gf", "Ground Floor Hallway",
                40, 40, 800, 140, new Color(220, 215, 205), new Color(100, 85, 70)));
        s.addRoom(new InteriorRoom("room_101", "Room 101",
                40, 200, 360, 180, new Color(215, 208, 196), new Color(100, 85, 70)));
        s.addRoom(new InteriorRoom("room_102", "Room 102",
                480, 200, 360, 180, new Color(215, 208, 196), new Color(100, 85, 70)));
        s.addRoom(new InteriorRoom("room_103", "Room 103",
                40, 400, 360, 180, new Color(215, 208, 196), new Color(100, 85, 70)));
        s.addRoom(new InteriorRoom("room_104", "Room 104",
                480, 400, 360, 180, new Color(215, 208, 196), new Color(100, 85, 70)));
        EntranceData exit = new EntranceData("sal_exit", "SAL Building",
                "SAL Building", 440f, 645f, null, 0, 0, 0, 0);
        exit.triggerRadius = 55f;
        s.addExit(exit);
        return s;
    }

    private InteriorScene buildNgeBldg() {
        InteriorScene s = new InteriorScene("nge_interior", "NGE Building (CCS & Allied Health)",
                960f, 720f, new Color(214, 216, 222));
        s.defaultSpawnX = 480f; s.defaultSpawnZ = 635f;
        s.addRoom(new InteriorRoom("ccs_lab_1", "CCS Computer Lab 1",
                50, 40, 410, 240, new Color(225, 232, 242), new Color(70, 90, 120)));
        s.addRoom(new InteriorRoom("ccs_lab_2", "CCS Computer Lab 2",
                500, 40, 410, 240, new Color(225, 232, 242), new Color(70, 90, 120)));
        s.addRoom(new InteriorRoom("nursing_lab", "Nursing & Science Lab",
                50, 310, 410, 220, new Color(230, 238, 232), new Color(70, 110, 85)));
        s.addRoom(new InteriorRoom("nge_lounge", "NGE Student Lounge",
                500, 310, 410, 220, new Color(235, 228, 215), new Color(110, 90, 70)));
        EntranceData exit = new EntranceData("nge_exit", "NGE Building",
                "NGE Building", 480f, 660f, null, 0, 0, 0, 0);
        exit.triggerRadius = 55f;
        s.addExit(exit);
        return s;
    }

    private InteriorScene buildGleBldg() {
        InteriorScene s = new InteriorScene("gle_interior", "GLE Building (8F)",
                960f, 720f, new Color(205, 218, 215));
        s.defaultSpawnX = 480f; s.defaultSpawnZ = 635f;
        s.addRoom(new InteriorRoom("gle_auditorium", "GLE Multi-Purpose Hall",
                50, 40, 860, 240, new Color(216, 230, 226), new Color(45, 110, 95)));
        s.addRoom(new InteriorRoom("cpe_lab", "Computer Engineering Lab",
                50, 310, 410, 220, new Color(220, 232, 238), new Color(55, 95, 115)));
        s.addRoom(new InteriorRoom("gle_lecture", "GLE Lecture Room 402",
                500, 310, 410, 220, new Color(226, 226, 218), new Color(85, 95, 80)));
        EntranceData exit = new EntranceData("gle_exit", "GLE Building",
                "GLE Building", 480f, 660f, null, 0, 0, 0, 0);
        exit.triggerRadius = 55f;
        s.addExit(exit);
        return s;
    }

    private InteriorScene buildAcadBldg() {
        InteriorScene s = new InteriorScene("acad_interior", "Academic Building (CEA)",
                920f, 700f, new Color(210, 216, 224));
        s.defaultSpawnX = 460f; s.defaultSpawnZ = 620f;
        s.addRoom(new InteriorRoom("cea_drafting", "Architecture Drafting Studio",
                45, 40, 400, 240, new Color(232, 232, 228), new Color(75, 95, 125)));
        s.addRoom(new InteriorRoom("eng_hall", "Engineering Lecture Hall",
                475, 40, 400, 240, new Color(222, 228, 238), new Color(75, 95, 125)));
        s.addRoom(new InteriorRoom("cea_faculty", "CEA Faculty & Consultation",
                45, 310, 830, 200, new Color(215, 220, 228), new Color(75, 95, 125)));
        EntranceData exit = new EntranceData("acad_exit", "Academic Building",
                "Academic Building", 460f, 645f, null, 0, 0, 0, 0);
        exit.triggerRadius = 55f;
        s.addExit(exit);
        return s;
    }

    private InteriorScene buildElemBldg() {
        InteriorScene s = new InteriorScene("elem_interior", "Elementary Building",
                880f, 680f, new Color(218, 228, 212));
        s.defaultSpawnX = 440f; s.defaultSpawnZ = 600f;
        s.addRoom(new InteriorRoom("elem_room_1", "Grade 5 Classroom",
                45, 40, 380, 220, new Color(234, 240, 226), new Color(75, 120, 75)));
        s.addRoom(new InteriorRoom("elem_room_2", "Grade 6 Classroom",
                455, 40, 380, 220, new Color(234, 240, 226), new Color(75, 120, 75)));
        s.addRoom(new InteriorRoom("elem_activity", "Elementary Activity Area",
                45, 290, 790, 200, new Color(225, 235, 220), new Color(75, 120, 75)));
        EntranceData exit = new EntranceData("elem_exit", "Elementary Building",
                "Elementary Building", 440f, 625f, null, 0, 0, 0, 0);
        exit.triggerRadius = 55f;
        s.addExit(exit);
        return s;
    }
}