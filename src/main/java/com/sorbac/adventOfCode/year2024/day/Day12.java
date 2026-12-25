package com.sorbac.adventOfCode.year2024.day;

import com.sorbac.adventOfCode.common.Direction;
import com.sorbac.adventOfCode.common.Grid;
import com.sorbac.adventOfCode.common.Loc;
import com.sorbac.adventOfCode.common.Pair;
import com.sorbac.adventOfCode.year2024.Day2024;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import static com.sorbac.adventOfCode.common.Direction.DOWN;
import static com.sorbac.adventOfCode.common.Direction.LEFT;
import static com.sorbac.adventOfCode.common.Direction.RIGHT;
import static com.sorbac.adventOfCode.common.Direction.UP;
import static java.util.stream.Collectors.groupingBy;

public class Day12 extends Day2024 {
    private static final int DAY = Integer.parseInt(Day12.class.getSimpleName().replaceFirst("Day", ""));

    protected Day12() {
        super(DAY);
    }

    protected Day12(String input) {
        super(DAY, input);
    }

    public static void main(String[] args) {
        new Day12().printParts(1533644, 936718);
        new Day12("AAAA\n" +
                "BBCD\n" +
                "BBCC\n" +
                "EEEC").printParts(140, 80);
        new Day12("OOOOO\n" +
                "OXOXO\n" +
                "OOOOO\n" +
                "OXOXO\n" +
                "OOOOO").printPart1(772);
        new Day12("RRRRIICCFF\n" +
                "RRRRIICCCF\n" +
                "VVRRRCCFFF\n" +
                "VVRCCCJFFF\n" +
                "VVVVCJJCFE\n" +
                "VVIVCCJJEE\n" +
                "VVIIICJJEE\n" +
                "MIIIIIJJEE\n" +
                "MIIISIJEEE\n" +
                "MMMISSJEEE").printPart1(1930);
//        new Day12(testInput2()).printPart2(2);
    }

    private static String testInput1() {
        return null;
    }

    private static String testInput2() {
        return testInput1();
    }

    @Override
    protected Object part1() {
        Grid grid = new Grid(day());
        Set<Set<Loc>> regions = breakToRegions(grid);
        return regions.stream().map(Day12::calculateRegion).mapToInt(pair -> (int) (pair.getFirst() * pair.getSecond())).sum();
    }

    private static Pair<Long, Long> calculateRegion(Set<Loc> locs) {
        long perimeter = 0;
        for (Loc loc : locs) {
            for(Direction direction : List.of(UP, DOWN, LEFT, RIGHT)) {
                Loc nextLoc = loc.move(direction);
                if (!locs.contains(nextLoc)) {
                    perimeter++;
                }
            }
        }
        return new Pair<>((long) locs.size(), perimeter);
    }

    private Set<Set<Loc>> breakToRegions(Grid intputGrid) {
        Grid grid = intputGrid.copy();
        Set<Loc> visited = new HashSet<>();
        Set<Set<Loc>> regions = new HashSet<>();
        grid.getLocAndValues().forEach(locAndVal -> {
            Loc loc = locAndVal.getFirst();
            if (!visited.contains(loc)) {
                Loc current = Loc.of(loc.row(), loc.col());
                Set<Loc> region = new HashSet<>();
                region.add(current);
                Queue<Loc> queue = new LinkedList<>();
                queue.add(current);
                while(!queue.isEmpty()) {
                    Loc next = queue.poll();
                    if (visited.contains(next)) {
                        continue;
                    }
                    visited.add(next);
                    List.of(UP, DOWN, LEFT, RIGHT).forEach(direction -> {
                        Loc nextLoc = next.move(direction);
                        if (grid.isInGrid(nextLoc) && grid.get(nextLoc) == grid.get(loc)) {
                            queue.add(nextLoc);
                            region.add(nextLoc);
                        }
                    });
                }
                regions.add(region);
            }
        });
        return regions;
    }

    @Override
    protected Object part2() {
        Grid grid = new Grid(day());
        Set<Set<Loc>> regions = breakToRegions(grid);
        List<Pair<Integer, Integer>> regionsCalc = regions.stream().map(Day12::calculateRegion2).toList();
        return regionsCalc.stream().mapToInt(pair -> (int) (pair.getFirst() * pair.getSecond())).sum();
    }

    private static Pair<Integer, Integer> calculateRegion2(Set<Loc> locs) {
        AtomicInteger sides = new AtomicInteger();
        Set<Pair<Loc, Direction>> sideParts = new HashSet<>();
        for(Loc loc : locs) {
            for(Direction direction : List.of(UP, DOWN, LEFT, RIGHT)) {
                Loc nextLoc = loc.move(direction);
                if (!locs.contains(nextLoc)) {
                    sideParts.add(new Pair<>(loc, direction));
                }
            }
        }

        List.of(UP, DOWN, LEFT, RIGHT).forEach(direction -> {
            Set<Pair<Loc, Direction>> sideDir = sideParts.stream().filter(pair -> pair.getSecond() == direction).collect(Collectors.toSet());
            Queue<Loc> visited = new LinkedList<>();
            for(Pair<Loc, Direction> pair : sideDir) {
                if(visited.contains(pair.getFirst())) {
                    continue;
                }
                Queue<Loc> queue = new LinkedList<>();
                queue.add(pair.getFirst());
                while (!queue.isEmpty()) {
                    Loc next = queue.poll();
                    visited.add(next);
                    List.of(UP, DOWN, LEFT, RIGHT).forEach(dir -> {
                        Loc nextLoc = next.move(dir);
                        if (sideParts.contains(new Pair<>(nextLoc, direction)) && !visited.contains(nextLoc)) {
                            queue.add(nextLoc);
                        }
                    });

                }
                sides.getAndIncrement();
            }
        });
        return new Pair<>(locs.size(), sides.intValue());
    }
}
