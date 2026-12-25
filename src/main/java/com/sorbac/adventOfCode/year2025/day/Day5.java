package com.sorbac.adventOfCode.year2025.day;

import com.sorbac.adventOfCode.year2025.Day2025;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Day5 extends Day2025 {
    private static final int DAY = Integer.parseInt(Day5.class.getSimpleName().replaceFirst("Day", ""));

    protected Day5() {
        super(DAY);
    }

    protected Day5(String input) {
        super(DAY, input);
    }

    public static void main(String[] args) {
        new Day5().printParts();
        new Day5(testInput1()).printPart1(3);
        new Day5(testInput2()).printPart2(14L);
    }

    @Override
    protected Object part1() {
        String[] itemsGroups = day().split("\n\n");
        List<Range> freshItems = Arrays.stream(itemsGroups[0].split("\n")).map(Range::new).toList();
        List<Long> items = Arrays.stream(itemsGroups[1].split("\n")).map(Long::parseLong).toList();
        return items.stream().mapToInt(item -> freshItems.stream().anyMatch(r -> r.contains(item)) ? 1 : 0).sum();
    }

    @Override
    protected Object part2() {
        String[] itemsGroups = day().split("\n\n");
        List<Range> freshItems = new ArrayList<>(Arrays.stream(itemsGroups[0].split("\n")).map(Range::new).toList());
        while (anyOverlaps(freshItems).isPresent()) {
            Optional<Range> overlaps = anyOverlaps(freshItems);
            freshItems = mergeOverlapped(overlaps.get(), freshItems);
        }
        return freshItems.stream().mapToLong(r -> r.end - r.start + 1).sum();
    }

    @NotNull
    private static List<Range> mergeOverlapped(Range range, List<Range> freshItems) {
        List<Range> toReturn = new ArrayList<>(freshItems);
        List<Range> toRemove = freshItems.stream().filter(r -> r.overlaps(range)).toList();
        toReturn.removeIf(toRemove::contains);
        Range merged = toRemove.stream().reduce(Range::merge).get();
        toReturn.add(merged);
        return toReturn;
    }

    private static Optional<Range> anyOverlaps(List<Range> freshItems) {
        return freshItems.stream().filter(r -> freshItems.stream().filter(r2 -> r != r2).anyMatch(r::overlaps)).findFirst();
    }

    private static String testInput1() {
        return "3-5\n" +
                "10-14\n" +
                "16-20\n" +
                "12-18\n" +
                "\n" +
                "1\n" +
                "5\n" +
                "8\n" +
                "11\n" +
                "17\n" +
                "32";
    }

    private static String testInput2() {
        return testInput1();
    }

    private class Range {
        private final long start;
        private final long end;

        public Range(String range) {
            String[] split = range.split("-");
            start = Long.parseLong(split[0]);
            end = Long.parseLong(split[1]);
        }

        public boolean contains(long num) {
            return num >= start && num <= end;
        }

        public boolean overlaps(Range other) {
            return contains(other.start) || contains(other.end) || other.contains(start) || other.contains(end);
        }

        public Range merge(Range other) {
            return new Range(Math.min(start, other.start) + "-" + Math.max(end, other.end));
        }
    }
}
