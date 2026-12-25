package com.sorbac.adventOfCode.year2025.day;

import com.sorbac.adventOfCode.year2025.Day2025;

import java.util.List;

public class Day1 extends Day2025 {
    private static final int DAY = Integer.parseInt(Day1.class.getSimpleName().replaceFirst("Day", ""));

    protected Day1() {
        super(DAY);
    }

    protected Day1(String input) {
        super(DAY, input);
    }

    public static void main(String[] args) {
        new Day1().printParts(1129, 6638);
        new Day1(testInput1()).printPart1(3);
        new Day1(testInput2()).printPart2(6);
        new Day1(testInput2_2()).printPart2(6 + 5 + 2);
    }

    @Override
    protected Object part1() {
        int sum = 0;
        int position = 50;
        List<Integer> values = dayStreamLines().map(s -> {
            if (s.charAt(0) == 'R') {
                return Integer.parseInt(s.substring(1));
            } else {
                return -Integer.parseInt(s.substring(1));
            }
        }).toList();
        for (Integer value : values) {
            position += value;
            position %= 100;
            if (position == 0) {
                sum++;
            }
        }
        return sum;
    }

    @Override
    protected Object part2() {
        int sum = 0;
        int position = 50;
        List<Integer> values = dayStreamLines().map(s -> {
            if (s.charAt(0) == 'R') {
                return Integer.parseInt(s.substring(1));
            } else {
                return -Integer.parseInt(s.substring(1));
            }
        }).toList();
        for (Integer value : values) {
            if (Math.abs(value) / 100 > 0) {
                sum += Math.abs(value) / 100;
                value %= 100;
                if (value == 0) continue;
            }
            int newPosition = position + value;
            if (position != 0 && (newPosition <= 0 || newPosition >= 100)) {
                sum++;
            }
            newPosition += 100;
            position = newPosition % 100;
        }
        return sum;
    }

    protected Object part2_old() {
        int sum = 0;
        int position = 50;
        List<Integer> values = dayStreamLines().map(s -> {
            if (s.charAt(0) == 'R') {
                return Integer.parseInt(s.substring(1));
            } else {
                return -Integer.parseInt(s.substring(1));
            }
        }).toList();
        for (Integer value : values) {
            int initialPosition = position;
            position += value;
            if (initialPosition != 0 && (position < 0 || position > 100)) {
                sum++;
            }
            position = Math.abs(position) % 100;
            if (position == 0) {
                sum++;
            }
            int absValue = Math.abs(value);
            if (initialPosition == 0 || position == 0) {
                absValue -= 100;
            }
            sum += absValue / 100;
        }
        return sum;
    }

    private static String testInput1() {
        return "L68\n" +
                "L30\n" +
                "R48\n" +
                "L5\n" +
                "R60\n" +
                "L55\n" +
                "L1\n" +
                "L99\n" +
                "R14\n" +
                "L82";
    }

    private static String testInput2() {
        return "R50\n" +
                "R500";
//        return "L68\n" +
//                "L30\n" +
//                "R48\n" +
//                "L5\n" +
//                "R60\n" +
//                "L55\n" +
//                "L1\n" +
//                "L99\n" +
//                "R14\n" +
//                "R500\n" +
//                "L282"
//                ;
    }

    private static String testInput2_2() {
        return "L68\n" +
                "L30\n" +
                "R48\n" +
                "L5\n" +
                "R60\n" +
                "L55\n" +
                "L1\n" +
                "L99\n" +
                "R14\n" +
                "R500\n" +
                "L282"
                ;
    }
}
