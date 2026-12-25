package com.sorbac.adventOfCode.year2024.day;

import com.sorbac.adventOfCode.year2024.Day2024;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Day7 extends Day2024 {
    private static final int DAY = Integer.parseInt(Day7.class.getSimpleName().replaceFirst("Day", ""));

    protected Day7() {
        super(DAY);
    }

    protected Day7(String input) {
        super(DAY, input);
    }

    public static void main(String[] args) {
        new Day7().printParts();
        new Day7(testInput()).printPart1(3749L);
        new Day7(testInput()).printPart2(11387L);
    }

    private static String testInput() {
        return "190: 10 19\n" +
                "3267: 81 40 27\n" +
                "83: 17 5\n" +
                "156: 15 6\n" +
                "7290: 6 8 6 15\n" +
                "161011: 16 10 13\n" +
                "192: 17 8 14\n" +
                "21037: 9 7 18 13\n" +
                "292: 11 6 16 20";
    }

    @Override
    protected Object part1() {
        return dayStreamLines().mapToLong(line -> {
            String[] split = line.split(": ");
            List<Long> ops = Arrays.stream(split[1].split(" ")).mapToLong(Long::parseLong).boxed().toList();
            return process(Long.parseLong(split[0]), ops);
        }).sum();
    }

    private long process(long result, List<Long> ops) {
        Set<Long> results = new HashSet<>();
        results.add(ops.getFirst());
        for (int i = 1; i < ops.size(); i++) {
            Set<Long> newResults = new HashSet<>();
            for (long prevResult : results) {
                newResults.add(prevResult + ops.get(i));
                newResults.add(prevResult * ops.get(i));
            }

            results = newResults;
        }
        if (results.contains(result)) {
            return result;
        }
        return 0;
    }

    private long process2(long result, List<Long> ops) {
        Set<Long> results = new HashSet<>();
        results.add(ops.getFirst());
        for (int i = 1; i < ops.size(); i++) {
            Set<Long> newResults = new HashSet<>();
            for (long prevResult : results) {
                newResults.add(prevResult + ops.get(i));
                newResults.add(prevResult * ops.get(i));
                // I want to find out the number of digits in the number
                newResults.add((long) (prevResult * get10x(ops.get(i))) + ops.get(i));
            }

            results = newResults;
        }
        if (results.contains(result)) {
            return result;
        }
        return 0;
    }

    private static double get10x(long x) {
        long rest = 1;
        while (x > 0) {
            rest *= 10;
            x /= 10;
        }
        return rest;
    }

    @Override
    protected Object part2() {
        return dayStreamLines().mapToLong(line -> {
            String[] split = line.split(": ");
            List<Long> ops = Arrays.stream(split[1].split(" ")).mapToLong(Long::parseLong).boxed().toList();
            return process2(Long.parseLong(split[0]), ops);
        }).sum();
    }
}
