package com.sorbac.adventOfCode.year2024.day;

import com.sorbac.adventOfCode.common.Direction;
import com.sorbac.adventOfCode.common.Grid;
import com.sorbac.adventOfCode.common.Loc;
import com.sorbac.adventOfCode.year2024.Day2024;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;

public class Day18 extends Day2024 {
    private static final int DAY = Integer.parseInt(Day18.class.getSimpleName().replaceFirst("Day", ""));

    private final Grid grid;
    private final int fallen;

    protected Day18(int gridSize) {
        super(DAY);
        this.grid = new Grid(gridSize, gridSize, '.');
        this.fallen = -1;
    }

    protected Day18(int gridSize, int fallen) {
        super(DAY);
        this.grid = new Grid(gridSize, gridSize, '.');
        this.fallen = fallen;
    }

    protected Day18(int gridSize, String input) {
        super(DAY, input);
        this.grid = new Grid(gridSize, gridSize, '.');
        this.fallen = -1;
    }

    protected Day18(int gridSize, int fallen, String input) {
        super(DAY, input);
        this.grid = new Grid(gridSize, gridSize, '.');
        this.fallen = fallen;
    }

    public static void main(String[] args) {
        new Day18(71, 1024).printPart1(270L);
        new Day18(71, 1024).printPart2(0L);
        new Day18(7, 12, testInput1()).printPart1(22L);
        new Day18(7, testInput2()).printPart2("6,1");
    }

    @Override
    protected Object part1() {
        List<Loc> corrupted = dayStreamLines()
                .map(l -> l.split(","))
                .map(coordinates -> Loc.of(Integer.parseInt(coordinates[1]), Integer.parseInt(coordinates[0])))
                .toList();
        corrupted.subList(0, fallen).forEach(loc -> grid.set(loc, '#'));
        return shortestPath(grid, Loc.of(0, 0), Loc.of(grid.width() - 1, grid.height() - 1));
    }

    @Override
    protected Object part2() {
        List<Loc> corrupted = dayStreamLines()
                .map(l -> l.split(","))
                .map(coordinates -> Loc.of(Integer.parseInt(coordinates[1]), Integer.parseInt(coordinates[0])))
                .toList();
        for(int fall = 0; fall < corrupted.size(); fall++) {
            Grid newGrid = grid.copy();
            corrupted.subList(0, fall).forEach(loc -> newGrid.set(loc, '#'));
            Loc lastLoc = fall > 0 ? corrupted.subList(0, fall).getLast() : null;
            if (shortestPath(newGrid, Loc.of(0, 0), Loc.of(newGrid.width() - 1, newGrid.height() - 1)) == -1) {
                Loc loc = corrupted.get(fall - 1);
                return loc.col() + "," + loc.row();
            }
        }
        return "not-found";
    }

    private long shortestPath(Grid grid, Loc start, Loc end) {
        AtomicLong path = new AtomicLong(0);
        Set<Loc> level = new HashSet<>();
        level.add(start);
        Set<Loc> visited = new HashSet<>();
        while(level.size() > 0) {
            Set<Loc> newLevel = new HashSet<>();
            if (level.contains(end)) {
                return path.longValue();
            }
            for (Loc loc : level) {
                visited.add(loc);
                List.of(Direction.UP, Direction.DOWN, Direction.LEFT, Direction.RIGHT).forEach(direction -> {
                    Loc newLoc = loc.move(direction);
                    if (grid.isInGrid(newLoc) && !visited.contains(newLoc) && grid.get(newLoc) != '#') {
                        newLevel.add(newLoc);
                    }
                });
            }
            level = newLevel;
            path.incrementAndGet();
        }
        return -1;
    }

    private static String testInput1() {
        return "5,4\n" +
                "4,2\n" +
                "4,5\n" +
                "3,0\n" +
                "2,1\n" +
                "6,3\n" +
                "2,4\n" +
                "1,5\n" +
                "0,6\n" +
                "3,3\n" +
                "2,6\n" +
                "5,1\n" +
                "1,2\n" +
                "5,5\n" +
                "2,5\n" +
                "6,5\n" +
                "1,4\n" +
                "0,4\n" +
                "6,4\n" +
                "1,1\n" +
                "6,1\n" +
                "1,0\n" +
                "0,5\n" +
                "1,6\n" +
                "2,0";
    }

    private static String testInput2() {
        return testInput1();
    }
}
