package com.sorbac.adventOfCode.year2024.day;

import com.sorbac.adventOfCode.common.Grid;
import com.sorbac.adventOfCode.common.Loc;
import com.sorbac.adventOfCode.common.Pair;
import com.sorbac.adventOfCode.year2024.Day2024;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public class Day14 extends Day2024 {
    private static final int DAY = Integer.parseInt(Day14.class.getSimpleName().replaceFirst("Day", ""));

    protected Day14() {
        super(DAY);
    }

    protected Day14(String input) {
        super(DAY, input);
    }

    public static void main(String[] args) {
        new Day14().printParts(221655456L);
//        new Day14(testInput1()).printPart1(12);
//        new Day14(testInput2()).printPart2(2);
    }

    @Override
    protected Object part1() {
        int rows = 103;
        int cols = 101;
        List<Pair<Loc, Loc>> initRobots = dayStreamLines().map(this::getRobots).toList();
        List<Loc> robots = initRobots.stream()
                .map(r -> processRobot(r, rows, cols, 100))
                .toList();
        List<List<Loc>> quandrants = divideQuandrants(robots, rows, cols);
        List<Long> list = quandrants.stream().mapToLong(List::size).boxed().toList();
        // I want to use stream API and multiply the values in the list
        return list.stream().mapToLong(Long::valueOf).reduce(1, (a, b) -> a * b);
    }

    @Override
    protected Object part2() {
        int rows = 103;
        int cols = 101;
        List<Pair<Loc, Loc>> robots = dayStreamLines().map(this::getRobots).toList();
        AtomicInteger seconds = new AtomicInteger(0);
        while(seconds.intValue() < 2000000) {
            List<Loc> list = robots.stream().map(Pair::getFirst).toList();
            List<List<Loc>> quadrants = divideQuandrants(list, rows, cols);
//            System.out.println("Seconds: " + seconds);
//            System.out.println("Quadrants: " + quadrants.stream().mapToLong(List::size).boxed().toList());
//            printRobots(list);
            robots = robots.stream()
                    .map(r -> processRobot2(r, rows, cols, 1))
                    .toList();
            String robotsMap = printRobots(list);
            if (robotsMap.contains("##########")) {
                System.out.println("Seconds: " + seconds);
                System.out.println(robotsMap);
                break;
            }
            seconds.incrementAndGet();
        }
        return true;
    }

    private String printRobots(List<Loc> robots) {
        int rows = 105;
        int cols = 105;
        Grid grid = new Grid(cols, rows, ' ');
        robots.forEach(l -> grid.apply(l, l, map -> '#'));
        return grid.toString();
    }

    private List<List<Loc>> divideQuandrants(List<Loc> robots, int rows, int cols) {
        List<List<Loc>> quandrants = List.of(new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
        for(Loc robot : robots) {
            if(robot.col() < cols / 2 && robot.row() < rows / 2) {
                quandrants.get(0).add(robot);
            } else if(robot.col() > cols / 2 && robot.row() < rows / 2) {
                quandrants.get(1).add(robot);
            } else if(robot.col() < cols / 2 && robot.row() > rows / 2) {
                quandrants.get(2).add(robot);
            } else if(robot.col() > cols / 2 && robot.row() > rows / 2) {
                quandrants.get(3).add(robot);
            }
        }
        return quandrants;
    }

    private Loc processRobot(Pair<Loc, Loc> r, int rows, int cols, int steps) {
        Loc robot = r.getFirst();
        Loc move = r.getSecond();
        for(int i = 0; i < steps; i++) {
            robot = robot.add(move);
            robot = Loc.of((robot.row() + rows) % rows, (robot.col() + cols) % cols);
        }
        return robot;
    }

    private Pair<Loc, Loc> processRobot2(Pair<Loc, Loc> r, int rows, int cols, int steps) {
        Loc robot = r.getFirst();
        Loc move = r.getSecond();
        for(int i = 0; i < steps; i++) {
            robot = robot.add(move);
            robot = Loc.of((robot.row() + rows) % rows, (robot.col() + cols) % cols);
        }
        return new Pair<>(robot, move);
    }

    private static String testInput1() {
        return "p=0,4 v=3,-3\n" +
                "p=6,3 v=-1,-3\n" +
                "p=10,3 v=-1,2\n" +
                "p=2,0 v=2,-1\n" +
                "p=0,0 v=1,3\n" +
                "p=3,0 v=-2,-2\n" +
                "p=7,6 v=-1,-3\n" +
                "p=3,0 v=-1,-2\n" +
                "p=9,3 v=2,3\n" +
                "p=7,3 v=-1,2\n" +
                "p=2,4 v=2,-3\n" +
                "p=9,5 v=-3,-3";
    }

    private static String testInput2() {
        return testInput1();
    }

    private Pair<Loc, Loc> getRobots(String s) {
        Pattern patternA = Pattern.compile("p=(-?\\d+),(-?\\d+) v=(-?\\d+),(-?\\d+)");
        Matcher matcherA = patternA.matcher(s);
        matcherA.find();
        return new Pair<>(Loc.of(Long.parseLong(matcherA.group(2)), Long.parseLong(matcherA.group(1))),
                Loc.of(Long.parseLong(matcherA.group(4)), Long.parseLong(matcherA.group(3))));
    }
}
