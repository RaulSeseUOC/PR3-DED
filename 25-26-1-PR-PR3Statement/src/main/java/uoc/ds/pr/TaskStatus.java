package uoc.ds.pr;

public enum TaskStatus {
    REGISTERED(0),
    IN_REVIEW(1),
    ASSIGNED(2),
    ACCEPTED(3),
    IN_PROGRESS(4),
    COMPLETED(5),
    REJECTED(6);
    private final int value;

    TaskStatus(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
