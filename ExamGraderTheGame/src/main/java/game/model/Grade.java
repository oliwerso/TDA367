package game.model;

public enum Grade {
    GRADE_3(3),
    GRADE_4(4),
    GRADE_5(5),
    GRADE_U(0),
    ;

    private final int value;

    Grade(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
