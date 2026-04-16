// JUnit 5 test suite: 5 test cases covering core system functionality

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Field;
import static org.junit.jupiter.api.Assertions.*;

public class FLCTest {

    private Timetable timetable;
    private BookingManager bookingManager;
    private Member alice;
    private Member bob;

    @BeforeEach
    public void setUp() throws Exception {
        // Reset BookingManager singleton between tests
        Field instanceField = BookingManager.class.getDeclaredField("instance");
        instanceField.setAccessible(true);
        instanceField.set(null, null);

        // Reset Review ID counter
        Review.resetCounter();

        timetable      = new Timetable();
        bookingManager = BookingManager.getInstance();
        alice = new Member(1, "Alice");
        bob   = new Member(2, "Bob");
    }

    // ── Test 1: BookingManager - successful booking ───────────────────────────
    @Test
    public void testBookLessonSuccess() {
        Lesson lesson = timetable.getLessonById("W1-SAT-MOR");
        assertNotNull(lesson, "Lesson W1-SAT-MOR should exist in timetable");

        Booking booking = bookingManager.bookLesson(alice, lesson);

        assertNotNull(booking, "Booking should be created successfully");
        assertEquals(BookingStatus.BOOKED, booking.getStatus());
        assertEquals(alice, booking.getMember());
        assertEquals(lesson, booking.getLesson());
        assertTrue(lesson.getEnrolledMembers().contains(alice));
    }

    // ── Test 2: Lesson - capacity constraint (max 4 members) ─────────────────
    @Test
    public void testLessonCapacityConstraint() {
        Lesson lesson = timetable.getLessonById("W2-SAT-MOR");
        assertNotNull(lesson);

        Member m1 = new Member(11, "M1");
        Member m2 = new Member(12, "M2");
        Member m3 = new Member(13, "M3");
        Member m4 = new Member(14, "M4");
        Member m5 = new Member(15, "M5");

        bookingManager.bookLesson(m1, lesson);
        bookingManager.bookLesson(m2, lesson);
        bookingManager.bookLesson(m3, lesson);
        bookingManager.bookLesson(m4, lesson);

        assertFalse(lesson.isAvailable(), "Lesson should be full after 4 bookings");

        Booking overflowBooking = bookingManager.bookLesson(m5, lesson);
        assertNull(overflowBooking, "5th booking should be rejected");
        assertEquals(4, lesson.getEnrolledCount(), "Enrolled count should remain 4");
    }

    // ── Test 3: BookingManager - duplicate booking rejected ───────────────────
    @Test
    public void testDuplicateBookingRejected() {
        Lesson lesson = timetable.getLessonById("W3-SUN-MOR");
        assertNotNull(lesson);

        Booking first = bookingManager.bookLesson(alice, lesson);
        assertNotNull(first, "First booking should succeed");

        Booking duplicate = bookingManager.bookLesson(alice, lesson);
        assertNull(duplicate, "Duplicate booking for same member and lesson should be rejected");

        long activeBookings = bookingManager.getAllBookings().stream()
                .filter(b -> b.getMember().equals(alice)
                          && b.getLesson().equals(lesson)
                          && b.getStatus() != BookingStatus.CANCELLED)
                .count();
        assertEquals(1, activeBookings, "Only one active booking should exist");
    }

    // ── Test 4: Lesson - average rating calculation ───────────────────────────
    @Test
    public void testAverageRatingCalculation() {
        Lesson lesson = timetable.getLessonById("W1-SUN-AFT");
        assertNotNull(lesson);

        // Seed attended bookings with known ratings
        bookingManager.seedAttendedBooking(alice, lesson, 4, "Good session");
        bookingManager.seedAttendedBooking(bob,   lesson, 2, "Not my favourite");

        double expected = (4 + 2) / 2.0;
        double actual   = lesson.getAverageRating();

        assertEquals(expected, actual, 0.001,
                "Average rating should be 3.0 for ratings 4 and 2");
    }

    // ── Test 5: ReportGenerator - champion exercise identified correctly ───────
    @Test
    public void testChampionExerciseByIncome() {
        // Box Fit price = £12.00 — book and attend 3 Box Fit sessions in month 4
        Lesson boxFit1 = timetable.getLessonById("W1-SUN-MOR"); // Box Fit
        Lesson boxFit2 = timetable.getLessonById("W2-SAT-AFT"); // Box Fit
        Lesson boxFit3 = timetable.getLessonById("W4-SAT-MOR"); // Box Fit

        Member m1 = new Member(21, "T1");
        Member m2 = new Member(22, "T2");
        Member m3 = new Member(23, "T3");

        bookingManager.seedAttendedBooking(m1, boxFit1, 5, "Great");
        bookingManager.seedAttendedBooking(m2, boxFit2, 4, "Good");
        bookingManager.seedAttendedBooking(m3, boxFit3, 5, "Excellent");

        // Yoga (£8) - 1 attendance only
        Lesson yoga1 = timetable.getLessonById("W1-SAT-MOR");
        bookingManager.seedAttendedBooking(m1, yoga1, 3, "Ok");

        // Box Fit income = 3 * 12 = £36, Yoga income = 1 * 8 = £8
        // Champion must be BOX_FIT
        ReportGenerator rg = new ReportGenerator(timetable, bookingManager);

        java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
        java.io.PrintStream originalOut = System.out;
        System.setOut(new java.io.PrintStream(out));
        rg.generateChampionReport(4);
        System.setOut(originalOut);

        String output = out.toString();
        assertTrue(output.contains("BOX FIT") || output.contains("Box Fit"),
                "Champion report should identify BOX FIT as the champion");
        assertTrue(output.contains("CHAMPION"),
                "Champion report should contain the word CHAMPION");
    }
}
