package com.sorbac.adventOfCode.year2025.day;

import com.sorbac.adventOfCode.common.Grid;
import com.sorbac.adventOfCode.common.Loc;
import com.sorbac.adventOfCode.common.Pair;
import com.sorbac.adventOfCode.year2025.Day2025;

public class Day4 extends Day2025 {
    private static final int DAY = Integer.parseInt(Day4.class.getSimpleName().replaceFirst("Day", ""));

    protected Day4() {
        super(DAY);
    }

    protected Day4(String input) {
        super(DAY, input);
    }

    public static void main(String[] args) {
        new Day4().printParts(1516, 9122);
        new Day4(testInput1()).printPart1(13);
        new Day4(testInput2()).printPart2(43);
    }

    @Override
    protected Object part1() {
        Grid grid = new Grid(day());
        Grid newGrid = new Grid(grid.width(), grid.height(), ' ');
        grid.getLocAndValues().stream().map(pair -> {
            if (pair.getSecond() == '@') {
                if (isAccessibleByForklift(grid, pair.getFirst())) {
                    return new Pair<>(pair.getFirst(), 'x');
                }
            }
            return pair;
        }).forEach(pair -> newGrid.set(pair.getFirst(), pair.getSecond()));
//        newGrid.print();
        return newGrid.getLocAndValues().stream().mapToInt(pair -> {
            if (pair.getSecond() == 'x') {
                return 1;
            }
            return 0;
        }).sum();
    }

    private boolean isAccessibleByForklift(Grid grid, Loc loc) {
        return grid.getAdjacentLocsStream(loc).mapToInt(l2 -> {
            if (grid.isInGrid(l2) && grid.get(l2) == '@') {
                return 1;
            }
            return 0;
        }).sum() < 4;
    }

    @Override
    protected Object part2() {
        Grid grid = new Grid(day());
        int removed = 0;
        int totalRemoved = 0;
        do {
            Grid newGrid = new Grid(grid.width(), grid.height(), ' ');
            Grid myGrid = grid.copy();
            myGrid.getLocAndValues().stream().map(pair -> {
                if (pair.getSecond() == '@') {
                    if (isAccessibleByForklift(myGrid, pair.getFirst())) {
                        return new Pair<>(pair.getFirst(), 'x');
                    }
                }
                return pair;
            }).forEach(pair -> newGrid.set(pair.getFirst(), pair.getSecond()));
//            newGrid.print();
            removed = newGrid.getLocAndValues().stream().mapToInt(pair -> {
                if (pair.getSecond() == 'x') {
                    return 1;
                }
                return 0;
            }).sum();
            totalRemoved += removed;
            newGrid.getLocAndValues().stream().filter(pair -> pair.getSecond() == 'x').forEach(pair -> newGrid.set(pair.getFirst(), '.'));
            grid = newGrid;
        } while (removed > 0);
        return totalRemoved;
    }

    private static String testInput1() {
        return "..@@.@@@@.\n" +
                "@@@.@.@.@@\n" +
                "@@@@@.@.@@\n" +
                "@.@@@@..@.\n" +
                "@@.@@@@.@@\n" +
                ".@@@@@@@.@\n" +
                ".@.@.@.@@@\n" +
                "@.@@@.@@@@\n" +
                ".@@@@@@@@.\n" +
                "@.@.@@@.@.";
    }

    private static String testInput2() {
        return testInput1();
    }
}
