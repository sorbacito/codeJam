package com.sorbac.adventOfCode.year2026;

import com.sorbac.adventOfCode.common.Day;

public abstract class Day2026 extends Day {
    protected static final int YEAR = Integer.parseInt(Day2026.class.getSimpleName().replaceFirst("Day", ""));

    protected Day2026(int day) {
        super(YEAR, day);
    }

    public Day2026(int day, String input) {
        super(YEAR, day, input);
    }

}
