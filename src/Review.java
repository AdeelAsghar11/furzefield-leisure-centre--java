public class Review {
    private static int idCounter = 1;

    private final int reviewId;
    private final Member member;
    private final Lesson lesson;
    private final int rating;
    private final String comment;

    public Review(Member member, Lesson lesson, int rating, String comment) {
        this.reviewId = idCounter++;
        this.member = member;
        this.lesson = lesson;
        this.rating = rating;
        this.comment = comment;
    }

    public static void resetCounter() {
        idCounter = 1;
    }

    public int getReviewId()     { return reviewId; }
    public Member getMember()    { return member; }
    public Lesson getLesson()    { return lesson; }
    public int getRating()       { return rating; }
    public String getComment()   { return comment; }

    @Override
    public String toString() {
        return String.format("Review#%d by %s | Rating: %d/5 | \"%s\"",
                reviewId, member.getName(), rating, comment);
    }
}
