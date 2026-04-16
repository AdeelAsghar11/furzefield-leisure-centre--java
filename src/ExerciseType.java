public enum ExerciseType {
    YOGA(8.00),
    ZUMBA(10.00),
    AQUACISE(7.00),
    BOX_FIT(12.00),
    BODY_BLITZ(11.00);

    private final double price;

    ExerciseType(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public String getDisplayName() {
        return name().replace("_", " ");
    }
}
