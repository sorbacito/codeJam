package com.sorbac.adventOfCode.year2025.day;

import com.sorbac.adventOfCode.common.Grid;
import com.sorbac.adventOfCode.common.Loc;
import com.sorbac.adventOfCode.year2025.Day2025;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Day7 extends Day2025 {
    private static final int DAY = Integer.parseInt(Day7.class.getSimpleName().replaceFirst("Day", ""));

    protected Day7() {
        super(DAY);
    }

    protected Day7(String input) {
        super(DAY, input);
    }

    public static void main(String[] args) {
        new Day7().printParts();
        new Day7(testInput1()).printPart1(21);
        new Day7(testInput2()).printPart2(40);
    }

    @Override
    protected Object part1() {
        long splitted = 0;
        Grid grid = new Grid(day());
        Loc start = grid.getLocOf('S');
        Set<Loc> beams = new HashSet<>();
        beams.add(start.down());
        grid.set(start.down(), '|');
        while (!beams.isEmpty()) {
            Set<Loc> newBeams = new HashSet<>();
            for (Loc beam : beams) {
                Loc newLoc = beam.down();
                if (grid.isOutOfBounds(newLoc)) {
                    continue;
                }
                if (grid.get(newLoc) == '^') {
                    newBeams.add(newLoc.left());
                    newBeams.add(newLoc.right());
                    splitted++;
                } else {
                    grid.set(newLoc, '|');
                    newBeams.add(newLoc);
                }
            }
            beams = newBeams;
        }
        grid.print();
        return splitted;
    }

    @Override
    protected Object part2() {
        List<String> list = dayStreamLines().toList();
        long[] timelines = new long[list.getFirst().length()];
        Arrays.fill(timelines, 1);
        for (int i = list.size() - 1; i >= 0; i--) {
            long[] newTimelines = new long[timelines.length];
            String line = list.get(i);
            for (int j = 0; j < line.length(); j++) {
                long value = 0;
                if (j - 1 >= 0) {
                    value += timelines[j - 1];
                }
                if (j + 1 < timelines.length) {
                    value += timelines[j + 1];
                }
                if (line.charAt(j) == '^') {
                    newTimelines[j] = value;
                } else if (line.charAt(j) == 'S') {
                    return value;
                } else {
                    newTimelines[j] = timelines[j];
                }
            }
            timelines = newTimelines;
        }
        return -1;
    }

    private static String testInput1() {
        return ".......S.......\n" +
                "...............\n" +
                ".......^.......\n" +
                "...............\n" +
                "......^.^......\n" +
                "...............\n" +
                ".....^.^.^.....\n" +
                "...............\n" +
                "....^.^...^....\n" +
                "...............\n" +
                "...^.^...^.^...\n" +
                "...............\n" +
                "..^...^.....^..\n" +
                "...............\n" +
                ".^.^.^.^.^...^.\n" +
                "...............";
    }

    private static String testInput2() {
        return testInput1();
    }
}
