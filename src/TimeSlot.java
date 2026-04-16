public enum TimeSlot {
    MORNING("Morning"),
    AFTERNOON("Afternoon"),
    EVENING("Evening");

    private final String display;

    TimeSlot(String display) {
        this.display = display;
    }

    public String getDisplay() {
        return display;
    }
}
