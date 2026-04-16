public class Booking {
    private final int bookingId;
    private final Member member;
    private Lesson lesson;
    private BookingStatus status;

    public Booking(int bookingId, Member member, Lesson lesson) {
        this.bookingId = bookingId;
        this.member    = member;
        this.lesson    = lesson;
        this.status    = BookingStatus.BOOKED;
    }

    public int getBookingId()      { return bookingId; }
    public Member getMember()      { return member; }
    public Lesson getLesson()      { return lesson; }
    public BookingStatus getStatus(){ return status; }

    public void setLesson(Lesson lesson) { this.lesson = lesson; }
    public void setStatus(BookingStatus status) { this.status = status; }

    @Override
    public String toString() {
        return String.format("Booking#%d | %-15s | %s | Status: %s",
                bookingId, member.getName(), lesson.toString(), status);
    }
}
