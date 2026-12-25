package com.sorbac.adventOfCode.year2024.day;

import com.sorbac.adventOfCode.common.Grid;
import com.sorbac.adventOfCode.common.Loc;
import com.sorbac.adventOfCode.common.Pair;
import com.sorbac.adventOfCode.year2024.Day2024;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sorbac.adventOfCode.common.Direction.DOWN;
import static com.sorbac.adventOfCode.common.Direction.LEFT;
import static com.sorbac.adventOfCode.common.Direction.RIGHT;
import static com.sorbac.adventOfCode.common.Direction.UP;

public class Day10 extends Day2024 {
    private static final int DAY = Integer.parseInt(Day10.class.getSimpleName().replaceFirst("Day", ""));

    protected Day10() {
        super(DAY);
    }

    protected Day10(String input) {
        super(DAY, input);
    }

    public static void main(String[] args) {
        new Day10().printParts(798, 1816);
        new Day10(testInput1()).printPart1(36);
        new Day10(testInput2()).printPart2(81);
    }

    private static String testInput1() {
        return "89010123\n" +
                "78121874\n" +
                "87430965\n" +
                "96549874\n" +
                "45678903\n" +
                "32019012\n" +
                "01329801\n" +
                "10456732";
    }

    private static String testInput2() {
        return testInput1();
    }

    @Override
    protected Object part1() {
        Grid grid = new Grid(day());
        List<Pair<Loc, Character>> trailheads = grid.getLocAndValues().stream().filter(pair -> pair.getSecond() == '0').toList();
        List<Integer> scores = trailheads.stream().mapToInt(loc -> calculateTrail(loc, grid)).boxed().toList();
        return scores.stream().mapToInt(Integer::intValue).sum();
    }

    private static int calculateTrail(Pair<Loc, Character> locCharacterPair, Grid grid) {
        Set<Loc> peaks = calculateAllPeaks(locCharacterPair, grid).stream().map(Pair::getFirst).collect(Collectors.toSet());
        return peaks.size();
    }

    @Override
    protected Object part2() {
        Grid grid = new Grid(day());
        List<Pair<Loc, Character>> trailheads = grid.getLocAndValues().stream().filter(pair -> pair.getSecond() == '0').toList();
        List<Integer> peaks = trailheads.stream().mapToInt(loc -> calculateAllTrails(loc, grid).size()).boxed().toList();
        return peaks.stream().mapToInt(Integer::intValue).sum();
    }

    private static List<Pair<Loc, Character>> calculateAllPeaks(Pair<Loc, Character> locCharacterPair, Grid grid) {
        List<Pair<Loc, Character>> peaks = new ArrayList<>();
        Queue<Pair<Loc, Character>> stash = new LinkedList<>();
        stash.add(locCharacterPair);
        while (!stash.isEmpty()) {
            Pair<Loc, Character> currentLoc = stash.poll();
            List.of(UP, DOWN, LEFT, RIGHT).forEach(direction -> {
                Loc newLoc = currentLoc.getFirst().move(direction);
                if (grid.isInGrid(newLoc)
                        && grid.get(newLoc) == grid.get(currentLoc.getFirst()) + 1) {
                    stash.add(new Pair<>(newLoc, grid.get(newLoc)));
                    if (grid.get(newLoc) == '9') {
                        peaks.add(new Pair<>(newLoc, grid.get(newLoc)));
                    }
                }
            });

        }
        return peaks;
    }

    private static List<Pair<Loc, Character>> calculateAllTrails(Pair<Loc, Character> locCharacterPair, Grid grid) {
        List<Pair<Loc, Character>> level = new ArrayList<>();
        level.add(locCharacterPair);
        for (int i = 0; i < 9; i ++) {
            List<Pair<Loc, Character>> newLevel = new ArrayList<>();
            for (Pair<Loc, Character> currentLoc : level) {
                List.of(UP, DOWN, LEFT, RIGHT).forEach(direction -> {
                    Loc newLoc = currentLoc.getFirst().move(direction);
                    if (grid.isInGrid(newLoc)
                            && grid.get(newLoc) - grid.get(currentLoc.getFirst()) == 1) {
                        newLevel.add(new Pair<>(newLoc, grid.get(newLoc)));
                    }
                });
            }
            level = newLevel;
        }
        return level;
    }
}
