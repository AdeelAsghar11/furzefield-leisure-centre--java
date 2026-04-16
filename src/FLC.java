import java.util.List;
import java.util.Scanner;

public class FLC {

    private static Timetable timetable;
    private static BookingManager bookingManager;
    private static ReportGenerator reportGenerator;
    private static List<Member> members;
    private static Scanner scanner;

    public static void main(String[] args) {
        // Ensure UTF-8 output on all platforms
        System.setOut(new java.io.PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        scanner        = new Scanner(System.in);
        timetable      = new Timetable();
        bookingManager = BookingManager.getInstance();
        reportGenerator = new ReportGenerator(timetable, bookingManager);
        members         = DataSeeder.seed(timetable, bookingManager);

        System.out.println("====================================================");
        System.out.println("   Welcome to Furzefield Leisure Centre (FLC)       ");
        System.out.println("====================================================");

        boolean running = true;
        while (running) {
            printMainMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1": bookLesson();        break;
                case "2": changeOrCancel();    break;
                case "3": attendLesson();      break;
                case "4": monthlyLessonReport(); break;
                case "5": championReport();    break;
                case "0": running = false;     break;
                default:  System.out.println("  Invalid option. Please try again.");
            }
        }
        System.out.println("  Thank you for using FLC. Goodbye!");
        scanner.close();
    }

    // ── Main menu ─────────────────────────────────────────────────────────────
    private static void printMainMenu() {
        System.out.println();
        System.out.println("  --- MAIN MENU ---");
        System.out.println("  1. Book a group exercise lesson");
        System.out.println("  2. Change / Cancel a booking");
        System.out.println("  3. Attend a lesson");
        System.out.println("  4. Monthly lesson report");
        System.out.println("  5. Monthly champion exercise type report");
        System.out.println("  0. Exit");
        System.out.print("  Enter choice: ");
    }

    // ── 1. Book a lesson ─────────────────────────────────────────────────────
    private static void bookLesson() {
        Member member = selectMember();
        if (member == null) return;

        System.out.println();
        System.out.println("  How would you like to view the timetable?");
        System.out.println("  1. By day (Saturday / Sunday)");
        System.out.println("  2. By exercise type");
        System.out.print("  Enter choice: ");
        String viewChoice = scanner.nextLine().trim();

        List<Lesson> displayed;
        if (viewChoice.equals("1")) {
            System.out.print("  Enter day (Saturday / Sunday): ");
            String day = scanner.nextLine().trim();
            if (!day.equalsIgnoreCase("Saturday") && !day.equalsIgnoreCase("Sunday")) {
                System.out.println("  Invalid day. Must be Saturday or Sunday.");
                return;
            }
            displayed = timetable.getLessonsByDay(day);
        } else if (viewChoice.equals("2")) {
            ExerciseType type = selectExerciseType();
            if (type == null) return;
            displayed = timetable.getLessonsByExercise(type);
        } else {
            System.out.println("  Invalid choice.");
            return;
        }

        System.out.println("  Available lessons:");
        timetable.displayLessons(displayed);

        System.out.print("  Enter Lesson ID to book (e.g. W1-SAT-MOR): ");
        String lessonId = scanner.nextLine().trim().toUpperCase();
        Lesson lesson = timetable.getLessonById(lessonId);
        if (lesson == null) {
            System.out.println("  Lesson not found.");
            return;
        }

        Booking booking = bookingManager.bookLesson(member, lesson);
        if (booking != null) {
            System.out.println("  Booking successful!");
            System.out.println("  " + booking);
        }
    }

    // ── 2. Change / Cancel ───────────────────────────────────────────────────
    private static void changeOrCancel() {
        Member member = selectMember();
        if (member == null) return;

        List<Booking> memberBookings = bookingManager.getBookingsForMember(member);
        if (memberBookings.isEmpty()) {
            System.out.println("  No active bookings found for this member.");
            return;
        }
        System.out.println("  Your current bookings:");
        for (Booking b : memberBookings) {
            System.out.println("  " + b);
        }

        System.out.print("  Enter Booking ID to modify: ");
        int bookingId = readInt();
        if (bookingId < 0) return;
        Booking booking = bookingManager.getBookingById(bookingId);
        if (booking == null || !booking.getMember().equals(member)) {
            System.out.println("  Booking not found for this member.");
            return;
        }

        System.out.println("  1. Change booking to a different lesson");
        System.out.println("  2. Cancel this booking");
        System.out.print("  Enter choice: ");
        String action = scanner.nextLine().trim();

        if (action.equals("1")) {
            System.out.println("  All lessons:");
            timetable.displayLessons(timetable.getAllLessons());
            System.out.print("  Enter new Lesson ID: ");
            String newId = scanner.nextLine().trim().toUpperCase();
            Lesson newLesson = timetable.getLessonById(newId);
            if (newLesson == null) {
                System.out.println("  Lesson not found.");
                return;
            }
            if (bookingManager.changeBooking(booking, newLesson)) {
                System.out.println("  Booking changed successfully!");
                System.out.println("  " + booking);
            }
        } else if (action.equals("2")) {
            if (bookingManager.cancelBooking(booking)) {
                System.out.println("  Booking #" + bookingId + " has been cancelled.");
            }
        } else {
            System.out.println("  Invalid choice.");
        }
    }

    // ── 3. Attend a lesson ───────────────────────────────────────────────────
    private static void attendLesson() {
        Member member = selectMember();
        if (member == null) return;

        List<Booking> memberBookings = bookingManager.getBookingsForMember(member);
        List<Booking> bookedOnly = memberBookings.stream()
                .filter(b -> b.getStatus() == BookingStatus.BOOKED)
                .collect(java.util.stream.Collectors.toList());

        if (bookedOnly.isEmpty()) {
            System.out.println("  No lessons available to attend (must have status BOOKED).");
            return;
        }
        System.out.println("  Your booked lessons:");
        for (Booking b : bookedOnly) {
            System.out.println("  " + b);
        }

        System.out.print("  Enter Booking ID to attend: ");
        int bookingId = readInt();
        if (bookingId < 0) return;
        Booking booking = bookingManager.getBookingById(bookingId);
        if (booking == null || !booking.getMember().equals(member)
                || booking.getStatus() != BookingStatus.BOOKED) {
            System.out.println("  Invalid booking ID or booking is not in BOOKED status.");
            return;
        }

        System.out.print("  Write your review (a few words or sentences): ");
        String comment = scanner.nextLine().trim();
        if (comment.isEmpty()) comment = "No comment provided.";

        int rating = -1;
        while (rating < 1 || rating > 5) {
            System.out.print("  Enter your rating (1=Very dissatisfied, 5=Very satisfied): ");
            rating = readInt();
            if (rating < 1 || rating > 5) {
                System.out.println("  Rating must be between 1 and 5.");
            }
        }

        if (bookingManager.attendLesson(booking, rating, comment)) {
            System.out.println("  Lesson attended and review recorded. Thank you!");
        }
    }

    // ── 4. Monthly lesson report ─────────────────────────────────────────────
    private static void monthlyLessonReport() {
        System.out.print("  Enter month number (e.g. 4 for April, 5 for May): ");
        int month = readInt();
        if (month < 1 || month > 12) {
            System.out.println("  Invalid month.");
            return;
        }
        reportGenerator.generateMonthlyLessonReport(month);
    }

    // ── 5. Champion report ───────────────────────────────────────────────────
    private static void championReport() {
        System.out.print("  Enter month number (e.g. 4 for April, 5 for May): ");
        int month = readInt();
        if (month < 1 || month > 12) {
            System.out.println("  Invalid month.");
            return;
        }
        reportGenerator.generateChampionReport(month);
    }

    // ── Helpers ───────────────────────────────────────────────────────────────
    private static Member selectMember() {
        System.out.println("  Registered members:");
        for (Member m : members) {
            System.out.printf("  [%2d] %s%n", m.getMemberId(), m.getName());
        }
        System.out.print("  Enter member ID: ");
        int id = readInt();
        if (id < 0) return null;
        return members.stream()
                .filter(m -> m.getMemberId() == id)
                .findFirst()
                .orElseGet(() -> { System.out.println("  Member not found."); return null; });
    }

    private static ExerciseType selectExerciseType() {
        ExerciseType[] types = ExerciseType.values();
        System.out.println("  Exercise types:");
        for (int i = 0; i < types.length; i++) {
            System.out.printf("  [%d] %s (£%.2f)%n", i + 1,
                    types[i].getDisplayName(), types[i].getPrice());
        }
        System.out.print("  Enter number: ");
        int choice = readInt();
        if (choice < 1 || choice > types.length) {
            System.out.println("  Invalid selection.");
            return null;
        }
        return types[choice - 1];
    }

    private static int readInt() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("  Invalid input. Please enter a number.");
            return -1;
        }
    }
}
