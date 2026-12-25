package com.sorbac.adventOfCode.year2025;

import com.sorbac.adventOfCode.common.Day;

public abstract class Day2025 extends Day {
    protected static final int YEAR = Integer.parseInt(Day2025.class.getSimpleName().replaceFirst("Day", ""));

    protected Day2025(int day) {
        super(YEAR, day);
    }

    public Day2025(int day, String input) {
        super(YEAR, day, input);
    }

}
