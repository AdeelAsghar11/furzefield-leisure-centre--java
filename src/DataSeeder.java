// Seeds 10 members and 25 attended bookings with reviews

import java.util.ArrayList;
import java.util.List;

public class DataSeeder {

    public static List<Member> seed(Timetable timetable, BookingManager bm) {
        List<Member> members = new ArrayList<>();

        // ── 10 pre-registered members ─────────────────────────────────────────
        members.add(new Member(1,  "Alice Carter"));
        members.add(new Member(2,  "Ben Hughes"));
        members.add(new Member(3,  "Chloe Patel"));
        members.add(new Member(4,  "David Osei"));
        members.add(new Member(5,  "Emma Wilson"));
        members.add(new Member(6,  "Finn McCarthy"));
        members.add(new Member(7,  "Grace Lee"));
        members.add(new Member(8,  "Hassan Ahmed"));
        members.add(new Member(9,  "Isla Brown"));
        members.add(new Member(10, "Jack Nguyen"));

        // ── Pre-seeded attended bookings with reviews (25 total) ─────────────
        // Lessons in April (weekends 1-4)
        Lesson w1SatMor = timetable.getLessonById("W1-SAT-MOR"); // Yoga
        Lesson w1SatAft = timetable.getLessonById("W1-SAT-AFT"); // Zumba
        Lesson w1SatEve = timetable.getLessonById("W1-SAT-EVE"); // Aquacise
        Lesson w1SunMor = timetable.getLessonById("W1-SUN-MOR"); // Box Fit
        Lesson w1SunAft = timetable.getLessonById("W1-SUN-AFT"); // Body Blitz
        Lesson w1SunEve = timetable.getLessonById("W1-SUN-EVE"); // Yoga

        Lesson w2SatMor = timetable.getLessonById("W2-SAT-MOR"); // Zumba
        Lesson w2SatAft = timetable.getLessonById("W2-SAT-AFT"); // Box Fit
        Lesson w2SatEve = timetable.getLessonById("W2-SAT-EVE"); // Body Blitz
        Lesson w2SunMor = timetable.getLessonById("W2-SUN-MOR"); // Aquacise
        Lesson w2SunAft = timetable.getLessonById("W2-SUN-AFT"); // Yoga

        Lesson w3SatMor = timetable.getLessonById("W3-SAT-MOR"); // Aquacise
        Lesson w3SunMor = timetable.getLessonById("W3-SUN-MOR"); // Yoga
        Lesson w3SunAft = timetable.getLessonById("W3-SUN-AFT"); // Zumba

        Lesson w4SatMor = timetable.getLessonById("W4-SAT-MOR"); // Box Fit
        Lesson w4SatAft = timetable.getLessonById("W4-SAT-AFT"); // Yoga
        Lesson w4SunMor = timetable.getLessonById("W4-SUN-MOR"); // Body Blitz

        // Weekend 1 - Saturday
        bm.seedAttendedBooking(members.get(0), w1SatMor, 5, "Fantastic Yoga session, very relaxing.");
        bm.seedAttendedBooking(members.get(1), w1SatMor, 4, "Great instructor, good pace.");
        bm.seedAttendedBooking(members.get(2), w1SatMor, 4, "Enjoyed every minute of it.");

        bm.seedAttendedBooking(members.get(3), w1SatAft, 3, "Zumba was fun but a bit too fast for me.");
        bm.seedAttendedBooking(members.get(4), w1SatAft, 5, "Best Zumba class I have ever attended!");

        bm.seedAttendedBooking(members.get(5), w1SatEve, 4, "Aquacise is a great low-impact workout.");
        bm.seedAttendedBooking(members.get(6), w1SatEve, 3, "Good session but pool was a bit cold.");

        // Weekend 1 - Sunday
        bm.seedAttendedBooking(members.get(0), w1SunMor, 5, "Box Fit is intense and brilliant.");
        bm.seedAttendedBooking(members.get(7), w1SunMor, 4, "Really enjoyed the Box Fit class.");
        bm.seedAttendedBooking(members.get(8), w1SunAft, 5, "Body Blitz pushed me to my limits!");
        bm.seedAttendedBooking(members.get(9), w1SunAft, 4, "Challenging but very rewarding.");
        bm.seedAttendedBooking(members.get(1), w1SunEve, 3, "Evening Yoga was pleasant and calm.");

        // Weekend 2 - Saturday
        bm.seedAttendedBooking(members.get(2), w2SatMor, 5, "High energy Zumba, loved it!");
        bm.seedAttendedBooking(members.get(3), w2SatMor, 4, "Great music and instructor.");
        bm.seedAttendedBooking(members.get(4), w2SatAft, 3, "Box Fit was tough, but I got through it.");
        bm.seedAttendedBooking(members.get(5), w2SatEve, 5, "Body Blitz evening class was amazing.");

        // Weekend 2 - Sunday
        bm.seedAttendedBooking(members.get(6), w2SunMor, 4, "Aquacise on Sunday morning, perfect start.");
        bm.seedAttendedBooking(members.get(7), w2SunAft, 5, "Yoga cleared my mind completely.");

        // Weekend 3
        bm.seedAttendedBooking(members.get(8), w3SatMor, 4, "Aquacise is always a pleasure.");
        bm.seedAttendedBooking(members.get(9), w3SunMor, 5, "Sunday Yoga is my favourite.");
        bm.seedAttendedBooking(members.get(0), w3SunAft, 4, "Zumba in the afternoon is so fun.");

        // Weekend 4
        bm.seedAttendedBooking(members.get(1), w4SatMor, 5, "Box Fit Saturday morning sets me up for the week.");
        bm.seedAttendedBooking(members.get(2), w4SatAft, 4, "Relaxing Yoga after a busy week.");
        bm.seedAttendedBooking(members.get(3), w4SunMor, 3, "Body Blitz was intense, needed a rest after.");
        bm.seedAttendedBooking(members.get(4), w4SunMor, 5, "Best Body Blitz session so far.");

        return members;
    }
}
