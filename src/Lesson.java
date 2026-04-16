import java.util.ArrayList;
import java.util.List;

public class Lesson {
    private final String lessonId;
    private final ExerciseType exerciseType;
    private final TimeSlot timeSlot;
    private final String day;
    private final int weekendNumber;
    private final int month;
    private static final int CAPACITY = 4;
    private final List<Member> enrolledMembers;
    private final List<Review> reviews;

    public Lesson(String lessonId, ExerciseType exerciseType, TimeSlot timeSlot,
                  String day, int weekendNumber, int month) {
        this.lessonId      = lessonId;
        this.exerciseType  = exerciseType;
        this.timeSlot      = timeSlot;
        this.day           = day;
        this.weekendNumber = weekendNumber;
        this.month         = month;
        this.enrolledMembers = new ArrayList<>();
        this.reviews         = new ArrayList<>();
    }

    public boolean isAvailable() {
        return enrolledMembers.size() < CAPACITY;
    }

    public boolean addMember(Member m) {
        if (!isAvailable()) return false;
        enrolledMembers.add(m);
        return true;
    }

    public boolean removeMember(Member m) {
        return enrolledMembers.remove(m);
    }

    public void addReview(Review r) {
        reviews.add(r);
    }

    public double getAverageRating() {
        if (reviews.isEmpty()) return 0.0;
        return reviews.stream().mapToInt(Review::getRating).average().orElse(0.0);
    }

    public int getAttendedCount(List<Booking> bookings) {
        return (int) bookings.stream()
                .filter(b -> b.getLesson().equals(this)
                          && b.getStatus() == BookingStatus.ATTENDED)
                .count();
    }

    public double getIncome(List<Booking> bookings) {
        return getAttendedCount(bookings) * exerciseType.getPrice();
    }

    public String getLessonId()          { return lessonId; }
    public ExerciseType getExerciseType(){ return exerciseType; }
    public TimeSlot getTimeSlot()        { return timeSlot; }
    public String getDay()               { return day; }
    public int getWeekendNumber()        { return weekendNumber; }
    public int getMonth()                { return month; }
    public List<Member> getEnrolledMembers() { return enrolledMembers; }
    public List<Review> getReviews()     { return reviews; }
    public int getCapacity()             { return CAPACITY; }
    public int getEnrolledCount()        { return enrolledMembers.size(); }

    @Override
    public String toString() {
        return String.format("[%s] Weekend%d %s | %s | %-12s | \u00A3%.2f | %d/%d spaces",
                lessonId, weekendNumber, day, timeSlot.getDisplay(),
                exerciseType.getDisplayName(), exerciseType.getPrice(),
                enrolledMembers.size(), CAPACITY);
    }
}