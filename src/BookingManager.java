// BookingManager: handles all booking operations (Singleton pattern)

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class BookingManager {

    private static BookingManager instance;
    private final List<Booking> bookings = new ArrayList<>();
    private int bookingIdCounter = 1;

    private BookingManager() {}

    public static BookingManager getInstance() {
        if (instance == null) {
            instance = new BookingManager();
        }
        return instance;
    }

    // ── Book a lesson ─────────────────────────────────────────────────────────
    public Booking bookLesson(Member member, Lesson lesson) {
        if (!lesson.isAvailable()) {
            System.out.println("  Booking failed: this lesson is full (max 4 members).");
            return null;
        }
        if (isDuplicateBooking(member, lesson)) {
            System.out.println("  Booking failed: you already have a booking for this lesson.");
            return null;
        }
        if (hasTimeConflict(member, lesson)) {
            System.out.println("  Booking failed: you already have a booking at the same time slot on that day.");
            return null;
        }
        lesson.addMember(member);
        Booking booking = new Booking(bookingIdCounter++, member, lesson);
        bookings.add(booking);
        return booking;
    }

    // ── Change a booking ──────────────────────────────────────────────────────
    public boolean changeBooking(Booking booking, Lesson newLesson) {
        if (booking.getStatus() == BookingStatus.CANCELLED) {
            System.out.println("  Change failed: this booking has been cancelled.");
            return false;
        }
        if (booking.getStatus() == BookingStatus.ATTENDED) {
            System.out.println("  Change failed: this lesson has already been attended.");
            return false;
        }
        if (!newLesson.isAvailable()) {
            System.out.println("  Change failed: the new lesson is full.");
            return false;
        }
        if (isDuplicateBooking(booking.getMember(), newLesson)) {
            System.out.println("  Change failed: you already have a booking for that lesson.");
            return false;
        }
        if (hasTimeConflictExcluding(booking.getMember(), newLesson, booking)) {
            System.out.println("  Change failed: time conflict with another booking.");
            return false;
        }
        // Release place on old lesson
        booking.getLesson().removeMember(booking.getMember());
        booking.setStatus(BookingStatus.CHANGED);

        // Enrol on new lesson
        newLesson.addMember(booking.getMember());
        booking.setLesson(newLesson);
        booking.setStatus(BookingStatus.BOOKED);
        return true;
    }

    // ── Cancel a booking ──────────────────────────────────────────────────────
    public boolean cancelBooking(Booking booking) {
        if (booking.getStatus() == BookingStatus.CANCELLED) {
            System.out.println("  This booking is already cancelled.");
            return false;
        }
        if (booking.getStatus() == BookingStatus.ATTENDED) {
            System.out.println("  Cannot cancel a lesson that has already been attended.");
            return false;
        }
        booking.getLesson().removeMember(booking.getMember());
        booking.setStatus(BookingStatus.CANCELLED);
        return true;
    }

    // ── Attend a lesson ───────────────────────────────────────────────────────
    public boolean attendLesson(Booking booking, int rating, String comment) {
        if (booking.getStatus() != BookingStatus.BOOKED) {
            System.out.println("  Cannot attend: booking status is " + booking.getStatus() + ".");
            return false;
        }
        booking.setStatus(BookingStatus.ATTENDED);
        Review review = new Review(booking.getMember(), booking.getLesson(), rating, comment);
        booking.getLesson().addReview(review);
        return true;
    }

    // ── Seed an already-attended booking (used by DataSeeder) ─────────────────
    public Booking seedAttendedBooking(Member member, Lesson lesson, int rating, String comment) {
        if (!lesson.isAvailable()) return null;
        lesson.addMember(member);
        Booking b = new Booking(bookingIdCounter++, member, lesson);
        b.setStatus(BookingStatus.ATTENDED);
        Review r = new Review(member, lesson, rating, comment);
        lesson.addReview(r);
        bookings.add(b);
        return b;
    }

    // ── Helpers ───────────────────────────────────────────────────────────────
    public boolean isDuplicateBooking(Member member, Lesson lesson) {
        return bookings.stream()
                .anyMatch(b -> b.getMember().equals(member)
                        && b.getLesson().equals(lesson)
                        && b.getStatus() != BookingStatus.CANCELLED);
    }

    public boolean hasTimeConflict(Member member, Lesson newLesson) {
        return bookings.stream()
                .anyMatch(b -> b.getMember().equals(member)
                        && b.getStatus() != BookingStatus.CANCELLED
                        && b.getLesson().getWeekendNumber() == newLesson.getWeekendNumber()
                        && b.getLesson().getDay().equals(newLesson.getDay())
                        && b.getLesson().getTimeSlot() == newLesson.getTimeSlot());
    }

    private boolean hasTimeConflictExcluding(Member member, Lesson newLesson, Booking exclude) {
        return bookings.stream()
                .anyMatch(b -> !b.equals(exclude)
                        && b.getMember().equals(member)
                        && b.getStatus() != BookingStatus.CANCELLED
                        && b.getLesson().getWeekendNumber() == newLesson.getWeekendNumber()
                        && b.getLesson().getDay().equals(newLesson.getDay())
                        && b.getLesson().getTimeSlot() == newLesson.getTimeSlot());
    }

    public Booking getBookingById(int id) {
        return bookings.stream()
                .filter(b -> b.getBookingId() == id)
                .findFirst()
                .orElse(null);
    }

    public List<Booking> getBookingsForMember(Member member) {
        return bookings.stream()
                .filter(b -> b.getMember().equals(member)
                          && b.getStatus() != BookingStatus.CANCELLED)
                .collect(Collectors.toList());
    }

    public List<Booking> getAllBookings() {
        return bookings;
    }
}
