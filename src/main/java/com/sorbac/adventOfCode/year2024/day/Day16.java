package com.sorbac.adventOfCode.year2024.day;

import com.sorbac.adventOfCode.common.Direction;
import com.sorbac.adventOfCode.common.Grid;
import com.sorbac.adventOfCode.common.Loc;
import com.sorbac.adventOfCode.common.Pair;
import com.sorbac.adventOfCode.year2024.Day2024;
import lombok.Value;

import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;

public class Day16 extends Day2024 {
    private static final int DAY = Integer.parseInt(Day16.class.getSimpleName().replaceFirst("Day", ""));

    protected Day16() {
        super(DAY);
    }

    protected Day16(String input) {
        super(DAY, input);
    }

    public static void main(String[] args) {
        new Day16().printParts(90460L, 575);
        new Day16(testInput1()).printParts(7036L, 45);
        new Day16(testInput1_1()).printParts(11048L, 64);
//        new Day16(testInput2()).printPart2(2);
    }

    @Override
    protected Object part1() {
        Grid grid = new Grid(day());
        return smallestPath(grid).left();
    }

    @Override
    protected Object part2() {
        Grid grid = new Grid(day());
        Pair<Long, Set<Loc>> longSetPair = smallestPath(grid);
        Set<Loc> visited = longSetPair.right();
        Grid newGrid = grid.copy();
        newGrid.apply(lc -> visited.contains(lc) ? 'O' : grid.get(lc));
//        newGrid.print();

        return longSetPair.right().size();
    }


    private Pair<Long, Set<Loc>> smallestPath(Grid grid) {
        Loc start = grid.getLocOf('S');
        Loc end = grid.getLocOf('E');
        long minScore = Long.MAX_VALUE;
        Set<Loc> allLocs = new HashSet<>();

        Map<Pair<Loc, Direction>, Long> explored = new HashMap<>();
        Queue<Path> paths = new PriorityQueue<>();
        paths.add(new Path(start, Direction.UP, Set.of(start), 0, 0));
        paths.add(new Path(start, Direction.DOWN, Set.of(start), 0, 0));
        paths.add(new Path(start, Direction.LEFT, Set.of(start), 0, 0));
        paths.add(new Path(start, Direction.RIGHT, Set.of(start), 0, 0));
        while (!paths.isEmpty()) {
            Path path = paths.poll();
            Loc loc = path.getLoc();
            Direction dir = path.getDir();
            long score = path.score;
            Set<Loc> visited = path.visited;
            Pair<Loc, Direction> keyExplored = new Pair<>(loc, dir);
            if (explored.containsKey(keyExplored)
                && explored.get(keyExplored) < score) {
                continue;
            } else {
                explored.put(keyExplored, score);
            }
            if (grid.get(loc) == 'E') {
//                Grid newGrid = grid.copy();
//                newGrid.apply(lc -> visited.contains(lc) ? 'X' : grid.get(lc));
//                System.out.println("Score: " + score);
//                newGrid.print();
                long resScore = score + 1000;
                if (resScore == minScore) {
                    allLocs.addAll(visited);
                } else if (resScore < minScore) {
                    minScore = resScore;
                    allLocs = new HashSet<>(visited);
                }
            }
            for (Direction newDir : List.of(dir, dir.turnLeft(), dir.turnRight())) {
                Loc nextLoc = loc.move(newDir);
                char nextC = grid.get(nextLoc);
                if (grid.isInGrid(nextLoc)
                        && nextC != '#'
                        && !visited.contains(nextLoc)) {
                    Set<Loc> newVisited = new HashSet<>(visited);
                    newVisited.add(nextLoc);
                    long newScoreAdd = newDir == dir ? 1 : 1001;
                    paths.add(new Path(nextLoc, newDir, newVisited, score + newScoreAdd, nextLoc.manhattanDistance(end)));
                }
            }
        }
        return new Pair<>(minScore, allLocs);
    }

    @Value
    private static class Path implements Comparable<Path> {
        Loc loc;
        Direction dir;
        Set<Loc> visited;
        long score;
        long manhatanDistance;


        @Override
        public int compareTo(Path o) {
            return Long.compare(score, o.score);
        }
    }

    private static String testInput1_1() {
        return "#################\n" +
                "#...#...#...#..E#\n" +
                "#.#.#.#.#.#.#.#.#\n" +
                "#.#.#.#...#...#.#\n" +
                "#.#.#.#.###.#.#.#\n" +
                "#...#.#.#.....#.#\n" +
                "#.#.#.#.#.#####.#\n" +
                "#.#...#.#.#.....#\n" +
                "#.#.#####.#.###.#\n" +
                "#.#.#.......#...#\n" +
                "#.#.###.#####.###\n" +
                "#.#.#...#.....#.#\n" +
                "#.#.#.#####.###.#\n" +
                "#.#.#.........#.#\n" +
                "#.#.#.#########.#\n" +
                "#S#.............#\n" +
                "#################";
    }

    private static String testInput1() {
        return "###############\n" +
                "#.......#....E#\n" +
                "#.#.###.#.###.#\n" +
                "#.....#.#...#.#\n" +
                "#.###.#####.#.#\n" +
                "#.#.#.......#.#\n" +
                "#.#.#####.###.#\n" +
                "#...........#.#\n" +
                "###.#.#####.#.#\n" +
                "#...#.....#.#.#\n" +
                "#.#.#.###.#.#.#\n" +
                "#.....#...#.#.#\n" +
                "#.###.#.#.#.#.#\n" +
                "#S..#.....#...#\n" +
                "###############";
    }

    private static String testInput2() {
        return testInput1();
    }
}
