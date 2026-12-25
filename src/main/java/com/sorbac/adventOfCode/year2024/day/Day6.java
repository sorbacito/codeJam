package com.sorbac.adventOfCode.year2024.day;

import com.sorbac.adventOfCode.common.Direction;
import com.sorbac.adventOfCode.common.Loc;
import com.sorbac.adventOfCode.common.Pair;
import com.sorbac.adventOfCode.year2024.Day2024;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Day6 extends Day2024 {
    private static final int DAY = Integer.parseInt(Day6.class.getSimpleName().replaceFirst("Day", ""));

    protected Day6() {
        super(DAY);
    }

    protected Day6(String input) {
        super(DAY, input);
    }

    public static void main(String[] args) {
        new Day6().printParts(5153, 1711);
        new Day6(testInput()).printPart1(41);
        new Day6(testInput()).printPart2(6);
    }

    private static String testInput() {
        return "....#.....\n" +
                ".........#\n" +
                "..........\n" +
                "..#.......\n" +
                ".......#..\n" +
                "..........\n" +
                ".#..^.....\n" +
                "........#.\n" +
                "#.........\n" +
                "......#...";
    }

    @Override
    protected Object part1() {
        Character[][] input = toChar2DArray(dayStreamLines().toList());
        Loc robot = findRobot(input);
        process(input, robot);
//        print(input);

        return (int) Arrays.stream(input).flatMap(Arrays::stream).filter(c -> c == 'X').count();
    }

    private void process(Character[][] input, Loc robot) {
        Loc current = robot;
        input[(int) current.y()][(int) current.x()]  = 'X';
        Direction direction = Direction.UP;
        while(true) {
            Loc next = current.move(direction);
            if(next.y() < 0 || next.y() >= input.length || next.x() < 0 || next.x() >= input[0].length) {
                break;
            }
            if(input[(int) next.y()][(int) next.x()] == '#') {
//                printCurrentInput(input);
                direction = direction.turnRight();
            } else {
                input[(int) next.y()][(int) next.x()]  = 'X';
                current = next;
            }
        }

    }

    private boolean isLoop(Character[][] input, Loc robot) {
        Loc current = robot;
        input[(int) current.y()][(int) current.x()]  = 'X';
        Direction direction = Direction.UP;
        Set<Pair<Loc, Direction>> visited = new HashSet<>();
        while(true) {
            Loc next = current.move(direction);
            if(next.y() < 0 || next.y() >= input.length || next.x() < 0 || next.x() >= input[0].length) {
                return false;
            }
            if(input[(int) next.y()][(int) next.x()] == '#') {
//                printCurrentInput(input);
                direction = direction.turnRight();
            } else {
                input[(int) next.y()][(int) next.x()]  = 'X';
                current = next;
            }
            if(visited.contains(new Pair<>(current, direction))) {
                return true;
            } else {
                visited.add(new Pair<>(current, direction));
            }
        }
    }

    private Loc findRobot(Character[][] input) {
        for(int row = 0; row < input.length; row++) {
            for(int column = 0; column < input[row].length; column++) {
                if(input[row][column] == '^') {
                    return Loc.of(row, column);
                }
            }
        }
        return null;
    }

    @Override
    protected Object part2() {
        Character[][] input = toChar2DArray(dayStreamLines().toList());
        Loc robot = findRobot(input);
        int count = 0;
        for (int row = 0; row < input.length; row++) {
            for (int column = 0; column < input[row].length; column++) {
                input = toChar2DArray(dayStreamLines().toList());
                if (input[row][column] == '.') {
                    input[row][column] = '#';
                    if (isLoop(input, robot)) {
//                        printCurrentInput(input);
                        count++;
                    }
                }
            }
        }

        return count;
    }
}
