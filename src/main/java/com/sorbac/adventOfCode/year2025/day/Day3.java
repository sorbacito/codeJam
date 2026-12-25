package com.sorbac.adventOfCode.year2025.day;

import com.sorbac.adventOfCode.year2025.Day2025;

public class Day3 extends Day2025 {
    private static final int DAY = Integer.parseInt(Day3.class.getSimpleName().replaceFirst("Day", ""));

    protected Day3() {
        super(DAY);
    }

    protected Day3(String input) {
        super(DAY, input);
    }

    public static void main(String[] args) {
        new Day3().printParts();
        new Day3(testInput1()).printPart1(357);
        new Day3(testInput2()).printPart2(3121910778619L);
    }

    @Override
    protected Object part1() {
        return dayStreamLines().mapToInt(s -> {
            int first = positionBiggest(s.substring(0, s.length() - 1));
            int second = positionBiggest(s.substring(first + 1)) + first + 1;
            int val = (s.charAt(first) - '0') * 10 + (s.charAt(second) - '0');
            return val;
        }).sum();
    }

    private int positionBiggest(String s) {
        int max = -1;
        int idx = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) - '0' > max) {
                max = s.charAt(i) - '0';
                idx = i;
            }
        }
        return idx;
    }

    @Override
    protected Object part2() {
        return dayStreamLines().mapToLong(s -> {
            long val = 0;
            int pos = -1;
            for (int i = 1; i <= 12; i++) {
                int biggest = positionBiggest(s.substring(pos + 1, s.length() - (12 - i)));
                pos += biggest + 1;
                val += (long) ((long) (s.charAt(pos) - '0') * Math.pow(10, 12 - i));
            }
            return val;
        }).sum();
    }

    private static String testInput1() {
        return "987654321111111\n" +
                "811111111111119\n" +
                "234234234234278\n" +
                "818181911112111";
    }

    private static String testInput2() {
        return testInput1();
    }
}
