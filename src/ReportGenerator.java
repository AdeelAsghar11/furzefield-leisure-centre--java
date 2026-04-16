// Generates monthly lesson attendance and champion income reports

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReportGenerator {

    private final Timetable timetable;
    private final BookingManager bookingManager;

    public ReportGenerator(Timetable timetable, BookingManager bookingManager) {
        this.timetable      = timetable;
        this.bookingManager = bookingManager;
    }

    // ── Report 1: Monthly attendance + average rating ─────────────────────────
    public void generateMonthlyLessonReport(int month) {
        List<Lesson> lessons = timetable.getLessonsByMonth(month);
        List<Booking> allBookings = bookingManager.getAllBookings();

        if (lessons.isEmpty()) {
            System.out.println("  No lessons found for month " + month + ".");
            return;
        }

        System.out.println();
        System.out.println("  ============================================================");
        System.out.printf ("  MONTHLY LESSON REPORT  --  Month: %02d%n", month);
        System.out.println("  ============================================================");
        System.out.printf ("  %-16s %-12s %-12s %-10s %-12s %s%n",
                "Lesson ID", "Day", "Exercise", "Time", "Attended", "Avg Rating");
        System.out.println("  " + "-".repeat(72));

        for (Lesson l : lessons) {
            int attended   = l.getAttendedCount(allBookings);
            double avgRating = l.getAverageRating();
            String ratingStr = attended == 0 ? "N/A"
                    : String.format("%.1f / 5.0", avgRating);
            System.out.printf("  %-16s %-12s %-12s %-10s %-12d %s%n",
                    l.getLessonId(),
                    l.getDay(),
                    l.getExerciseType().getDisplayName(),
                    l.getTimeSlot().getDisplay(),
                    attended,
                    ratingStr);
        }
        System.out.println("  " + "-".repeat(72));
        int totalAttended = lessons.stream()
                .mapToInt(l -> l.getAttendedCount(allBookings)).sum();
        System.out.printf("  Total attended across month %02d: %d%n", month, totalAttended);
        System.out.println("  ============================================================");
        System.out.println();
    }

    // ── Report 2: Monthly champion exercise type by income ────────────────────
    public void generateChampionReport(int month) {
        List<Lesson> lessons = timetable.getLessonsByMonth(month);
        List<Booking> allBookings = bookingManager.getAllBookings();

        if (lessons.isEmpty()) {
            System.out.println("  No lessons found for month " + month + ".");
            return;
        }

        Map<ExerciseType, Double> incomeMap = new HashMap<>();
        for (ExerciseType type : ExerciseType.values()) {
            incomeMap.put(type, 0.0);
        }

        for (Lesson l : lessons) {
            double income = l.getIncome(allBookings);
            incomeMap.merge(l.getExerciseType(), income, Double::sum);
        }

        ExerciseType champion = null;
        double highest = -1;
        for (Map.Entry<ExerciseType, Double> entry : incomeMap.entrySet()) {
            if (entry.getValue() > highest) {
                highest  = entry.getValue();
                champion = entry.getKey();
            }
        }

        System.out.println();
        System.out.println("  ============================================================");
        System.out.printf ("  MONTHLY CHAMPION EXERCISE REPORT  --  Month: %02d%n", month);
        System.out.println("  ============================================================");
        System.out.printf ("  %-16s %s%n", "Exercise Type", "Total Income (\u00A3)");
        System.out.println("  " + "-".repeat(36));
        for (ExerciseType type : ExerciseType.values()) {
            double income = incomeMap.get(type);
            String marker = type == champion ? "  <-- CHAMPION" : "";
            System.out.printf("  %-16s \u00A3%-10.2f%s%n",
                    type.getDisplayName(), income, marker);
        }
        System.out.println("  " + "-".repeat(36));
        System.out.printf("  Champion: %s with \u00A3%.2f income%n",
                champion != null ? champion.getDisplayName() : "N/A", highest);
        System.out.println("  ============================================================");
        System.out.println();
    }
}