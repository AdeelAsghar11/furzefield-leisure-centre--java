// Timetable: 48 lessons across 8 weekends

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Timetable {

    private final List<Lesson> lessons = new ArrayList<>();

    public Timetable() {
        buildTimetable();
    }

    private void addLesson(int wk, String day, TimeSlot slot, ExerciseType type, int month) {
        String dayCode = day.equals("Saturday") ? "SAT" : "SUN";
        String slotCode = slot == TimeSlot.MORNING ? "MOR"
                        : slot == TimeSlot.AFTERNOON ? "AFT" : "EVE";
        String id = String.format("W%d-%s-%s", wk, dayCode, slotCode);
        lessons.add(new Lesson(id, type, slot, day, wk, month));
    }

    private void buildTimetable() {
        // ── Month 4 (April): Weekends 1-4 ─────────────────────────────────────
        // Weekend 1
        addLesson(1,"Saturday", TimeSlot.MORNING,    ExerciseType.YOGA,       4);
        addLesson(1,"Saturday", TimeSlot.AFTERNOON,  ExerciseType.ZUMBA,      4);
        addLesson(1,"Saturday", TimeSlot.EVENING,    ExerciseType.AQUACISE,   4);
        addLesson(1,"Sunday",   TimeSlot.MORNING,    ExerciseType.BOX_FIT,    4);
        addLesson(1,"Sunday",   TimeSlot.AFTERNOON,  ExerciseType.BODY_BLITZ, 4);
        addLesson(1,"Sunday",   TimeSlot.EVENING,    ExerciseType.YOGA,       4);

        // Weekend 2
        addLesson(2,"Saturday", TimeSlot.MORNING,    ExerciseType.ZUMBA,      4);
        addLesson(2,"Saturday", TimeSlot.AFTERNOON,  ExerciseType.BOX_FIT,    4);
        addLesson(2,"Saturday", TimeSlot.EVENING,    ExerciseType.BODY_BLITZ, 4);
        addLesson(2,"Sunday",   TimeSlot.MORNING,    ExerciseType.AQUACISE,   4);
        addLesson(2,"Sunday",   TimeSlot.AFTERNOON,  ExerciseType.YOGA,       4);
        addLesson(2,"Sunday",   TimeSlot.EVENING,    ExerciseType.ZUMBA,      4);

        // Weekend 3
        addLesson(3,"Saturday", TimeSlot.MORNING,    ExerciseType.AQUACISE,   4);
        addLesson(3,"Saturday", TimeSlot.AFTERNOON,  ExerciseType.BODY_BLITZ, 4);
        addLesson(3,"Saturday", TimeSlot.EVENING,    ExerciseType.BOX_FIT,    4);
        addLesson(3,"Sunday",   TimeSlot.MORNING,    ExerciseType.YOGA,       4);
        addLesson(3,"Sunday",   TimeSlot.AFTERNOON,  ExerciseType.ZUMBA,      4);
        addLesson(3,"Sunday",   TimeSlot.EVENING,    ExerciseType.AQUACISE,   4);

        // Weekend 4
        addLesson(4,"Saturday", TimeSlot.MORNING,    ExerciseType.BOX_FIT,    4);
        addLesson(4,"Saturday", TimeSlot.AFTERNOON,  ExerciseType.YOGA,       4);
        addLesson(4,"Saturday", TimeSlot.EVENING,    ExerciseType.ZUMBA,      4);
        addLesson(4,"Sunday",   TimeSlot.MORNING,    ExerciseType.BODY_BLITZ, 4);
        addLesson(4,"Sunday",   TimeSlot.AFTERNOON,  ExerciseType.BOX_FIT,    4);
        addLesson(4,"Sunday",   TimeSlot.EVENING,    ExerciseType.AQUACISE,   4);

        // ── Month 5 (May): Weekends 5-8 ───────────────────────────────────────
        // Weekend 5
        addLesson(5,"Saturday", TimeSlot.MORNING,    ExerciseType.BODY_BLITZ, 5);
        addLesson(5,"Saturday", TimeSlot.AFTERNOON,  ExerciseType.AQUACISE,   5);
        addLesson(5,"Saturday", TimeSlot.EVENING,    ExerciseType.YOGA,       5);
        addLesson(5,"Sunday",   TimeSlot.MORNING,    ExerciseType.ZUMBA,      5);
        addLesson(5,"Sunday",   TimeSlot.AFTERNOON,  ExerciseType.BOX_FIT,    5);
        addLesson(5,"Sunday",   TimeSlot.EVENING,    ExerciseType.BODY_BLITZ, 5);

        // Weekend 6
        addLesson(6,"Saturday", TimeSlot.MORNING,    ExerciseType.YOGA,       5);
        addLesson(6,"Saturday", TimeSlot.AFTERNOON,  ExerciseType.BOX_FIT,    5);
        addLesson(6,"Saturday", TimeSlot.EVENING,    ExerciseType.BODY_BLITZ, 5);
        addLesson(6,"Sunday",   TimeSlot.MORNING,    ExerciseType.AQUACISE,   5);
        addLesson(6,"Sunday",   TimeSlot.AFTERNOON,  ExerciseType.BODY_BLITZ, 5);
        addLesson(6,"Sunday",   TimeSlot.EVENING,    ExerciseType.ZUMBA,      5);

        // Weekend 7
        addLesson(7,"Saturday", TimeSlot.MORNING,    ExerciseType.ZUMBA,      5);
        addLesson(7,"Saturday", TimeSlot.AFTERNOON,  ExerciseType.YOGA,       5);
        addLesson(7,"Saturday", TimeSlot.EVENING,    ExerciseType.BOX_FIT,    5);
        addLesson(7,"Sunday",   TimeSlot.MORNING,    ExerciseType.BODY_BLITZ, 5);
        addLesson(7,"Sunday",   TimeSlot.AFTERNOON,  ExerciseType.YOGA,       5);
        addLesson(7,"Sunday",   TimeSlot.EVENING,    ExerciseType.AQUACISE,   5);

        // Weekend 8
        addLesson(8,"Saturday", TimeSlot.MORNING,    ExerciseType.AQUACISE,   5);
        addLesson(8,"Saturday", TimeSlot.AFTERNOON,  ExerciseType.ZUMBA,      5);
        addLesson(8,"Saturday", TimeSlot.EVENING,    ExerciseType.BODY_BLITZ, 5);
        addLesson(8,"Sunday",   TimeSlot.MORNING,    ExerciseType.BOX_FIT,    5);
        addLesson(8,"Sunday",   TimeSlot.AFTERNOON,  ExerciseType.ZUMBA,      5);
        addLesson(8,"Sunday",   TimeSlot.EVENING,    ExerciseType.YOGA,       5);
    }

    public List<Lesson> getAllLessons() {
        return lessons;
    }

    public List<Lesson> getLessonsByDay(String day) {
        return lessons.stream()
                .filter(l -> l.getDay().equalsIgnoreCase(day))
                .collect(Collectors.toList());
    }

    public List<Lesson> getLessonsByExercise(ExerciseType type) {
        return lessons.stream()
                .filter(l -> l.getExerciseType() == type)
                .collect(Collectors.toList());
    }

    public List<Lesson> getLessonsByMonth(int month) {
        return lessons.stream()
                .filter(l -> l.getMonth() == month)
                .collect(Collectors.toList());
    }

    public Lesson getLessonById(String id) {
        return lessons.stream()
                .filter(l -> l.getLessonId().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null);
    }

    public void displayLessons(List<Lesson> list) {
        if (list.isEmpty()) {
            System.out.println("  No lessons found.");
            return;
        }
        System.out.println();
        System.out.printf("  %-16s %-10s %-12s %-14s %-8s %s%n",
                "Lesson ID", "Weekend", "Day", "Time", "Price", "Spaces");
        System.out.println("  " + "-".repeat(74));
        for (Lesson l : list) {
            System.out.printf("  %-16s %-10s %-12s %-14s \u00A3%-7.2f %d/%d%n",
                    l.getLessonId(),
                    "W" + l.getWeekendNumber(),
                    l.getDay(),
                    l.getTimeSlot().getDisplay(),
                    l.getExerciseType().getPrice(),
                    l.getEnrolledCount(),
                    l.getCapacity());
            System.out.printf("  %-16s %-10s %-12s %-14s%n",
                    "", "", l.getExerciseType().getDisplayName(), "");
        }
        System.out.println();
    }
}