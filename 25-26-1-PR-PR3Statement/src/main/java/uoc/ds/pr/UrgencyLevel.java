package uoc.ds.pr;

public enum UrgencyLevel {
    CRITICAL(5),
    URGENT(4),
    NORMAL(3),
    LOW(2),
    VERY_LOW(1);

    private final int priority;

    UrgencyLevel(int priority) {
        this.priority = priority;
    }

    public int getPriority() {
        return priority;
    }

    public static UrgencyLevel fromLevel(String level) {
        return fromLevel(Integer.parseInt(level));
    }

    public static UrgencyLevel fromLevel(int level) {
        for (UrgencyLevel u : values()) {
            if (u.getPriority() == level) {
                return u;
            }
        }
        throw new IllegalArgumentException("Invalid urgency level: " + level);
    }
}
