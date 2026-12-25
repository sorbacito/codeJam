package com.sorbac.adventOfCode.year2026.day;

import com.sorbac.adventOfCode.year2026.Day2026;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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
        new Day1(testInput1()).printPart1(36376469L);
        new Day1(testInput2()).printPart2(284762202L);
    }

    @Override
    protected Object part1() {
        return dayStreamLongs()
                .flatMap(List::stream)
                .collect(Collectors.groupingBy(x -> x, Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(3)
                .map(Map.Entry::getKey)
                .reduce(1L, (a, b) -> a * b);
    }

    @Override
    protected Object part2() {
        return dayStreamLongs()
                .flatMap(List::stream)
                .collect(Collectors.groupingBy(x -> x, Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .limit(3)
                .map(Map.Entry::getKey)
                .reduce(1L, (a, b) -> a * b);

    }

    private static String testInput1() {
        return null;
    }

    private static String testInput2() {
        return testInput1();
    }
}
