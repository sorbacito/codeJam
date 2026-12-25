package com.sorbac.adventOfCode.year2026.day;

import com.sorbac.adventOfCode.year2026.Day2026;

public class Day1 extends Day2026 {
    private static final int DAY = Integer.parseInt(Day1.class.getSimpleName().replaceFirst("Day", ""));

    protected Day1() {
        super(DAY);
    }

    protected Day1(String input) {
        super(DAY, input);
    }

    public static void main(String[] args) {
        new Day1().printParts();
        new Day1(testInput1()).printPart1(1);
        new Day1(testInput2()).printPart2(2);
    }

    @Override
    protected Object part1() {
        return null;
    }

    @Override
    protected Object part2() {
        return null;
    }

    private static String testInput1() {
        return null;
    }

    private static String testInput2() {
        return testInput1();
    }
}
