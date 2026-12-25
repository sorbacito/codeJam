package com.sorbac.adventOfCode.year2024.day;

import com.sorbac.adventOfCode.common.Direction;
import com.sorbac.adventOfCode.common.Loc;
import com.sorbac.adventOfCode.common.Pair;
import com.sorbac.adventOfCode.common.StartEndGrid;
import com.sorbac.adventOfCode.year2024.Day2024;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.stream.Collectors;

public class Day20 extends Day2024 {
    private static final int DAY = Integer.parseInt(Day20.class.getSimpleName().replaceFirst("Day", ""));
    private final long minimalSavedDistance;

    protected Day20(int minimalSavedDistance) {
        super(DAY);
        this.minimalSavedDistance = minimalSavedDistance;
    }

    protected Day20(String input, int minimalSavedDistance) {
        super(DAY, input);
        this.minimalSavedDistance = minimalSavedDistance;
    }

    public static void main(String[] args) {
        new Day20(100).printParts(1321, 971737);
        new Day20(testInput1(), 0).printPart1(44);
        new Day20(testInput2(), 50).printPart2(285);
    }

    @Override
    protected Object part1() {
        return solve(2);
    }

    @Override
    protected Object part2() {
        return solve(20);
    }

    private int solve(int maxCheatDistance) {
        Map<Long, Set<Pair<Loc, Loc>>> cheats = getAllCheats(maxCheatDistance);

        Map<Long, Set<Pair<Loc, Loc>>> filtered = cheats.entrySet().stream()
                .filter(e -> e.getKey() >= minimalSavedDistance).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
        return filtered.values().stream()
                .mapToInt(Set::size).sum();
    }

    private Map<Long, Set<Pair<Loc, Loc>>> getAllCheats(int maxCheatDistance) {
        StartEndGrid grid = new StartEndGrid(day(), 'S', 'E');
        Loc startLoc = grid.getStartLoc();
        Loc endLoc = grid.getEndLoc();
        Map<Loc, Long> distanceFromStart = new HashMap<>();
        long distance = 0;
        Queue<Loc> queue = new LinkedList<>();
        queue.add(startLoc);
        while(!queue.isEmpty()) {
            Loc current = queue.poll();
            distanceFromStart.put(current, distance++);
            Direction.streamOfValues().forEach(direction -> {
                Loc next = current.move(direction);
                if (grid.isInGrid(next) && grid.get(next) == '.' && !distanceFromStart.containsKey(next)) {
                    queue.add(next);
                }
            });
        }
        distanceFromStart.put(endLoc, distance);

        return distanceFromStart.entrySet().stream()
                .flatMap(e -> getAllPossibleCheatsFromLoc(e.getKey(), maxCheatDistance).stream())
                .filter(p -> distanceFromStart.containsKey(p.getSecond())
                        && distanceFromStart.get(p.getSecond()) - distanceFromStart.get(p.getFirst()) > p.getFirst().manhattanDistance(p.getSecond()))
                .map(p -> new Pair<>(p, distanceFromStart.get(p.getSecond()) - distanceFromStart.get(p.getFirst()) - p.getFirst().manhattanDistance(p.getSecond())))
                .collect(Collectors.groupingBy(Pair::getSecond, Collectors.mapping(Pair::getFirst, Collectors.toSet())));
    }

    private static Set<Pair<Loc, Loc>> getAllPossibleCheatsFromLoc(Loc loc, int distance) {
        return loc.getLocsWithinManhattanDistance(distance).stream()
                .map(l -> new Pair<>(loc, l)).collect(Collectors.toSet());
    }

    private static String testInput1() {
        return "###############\n" +
                "#...#...#.....#\n" +
                "#.#.#.#.#.###.#\n" +
                "#S#...#.#.#...#\n" +
                "#######.#.#.###\n" +
                "#######.#.#...#\n" +
                "#######.#.###.#\n" +
                "###..E#...#...#\n" +
                "###.#######.###\n" +
                "#...###...#...#\n" +
                "#.#####.#.###.#\n" +
                "#.#...#.#.#...#\n" +
                "#.#.#.#.#.#.###\n" +
                "#...#...#...###\n" +
                "###############";
    }

    private static String testInput2() {
        return testInput1();
    }
}
