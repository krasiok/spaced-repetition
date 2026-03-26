package com.example.spaced_repetition.model.enums;

public enum ForgettingCurve {
    FIRST_REP(1),
    SECOND_REP(3),
    THIRD_REP(7),
    FOURTH_REP(14),
    FIFTH_REP(30),
    SIXTH_REP(90),
    SEVENTH_REP(180),
    EIGHTH_REP(365);

    private final int repetitionInterval;

    ForgettingCurve(int repetitionInterval){
        this.repetitionInterval = repetitionInterval;
    }

    public int getRepetitionInterval() {
        return repetitionInterval;
    }

    public ForgettingCurve next(){
        ForgettingCurve[] values = values();
        int nextOrdinal = this.ordinal() +1;

        if(nextOrdinal >= values.length){
            return this;
        }
        return values[nextOrdinal];
    }
}
