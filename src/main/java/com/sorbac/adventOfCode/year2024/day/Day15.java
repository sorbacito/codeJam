package com.sorbac.adventOfCode.year2024.day;

import com.sorbac.adventOfCode.common.Direction;
import com.sorbac.adventOfCode.common.Grid;
import com.sorbac.adventOfCode.common.Loc;
import com.sorbac.adventOfCode.common.Pair;
import com.sorbac.adventOfCode.year2024.Day2024;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sorbac.adventOfCode.common.Direction.LEFT;

public class Day15 extends Day2024 {
    private static final int DAY = Integer.parseInt(Day15.class.getSimpleName().replaceFirst("Day", ""));

    protected Day15() {
        super(DAY);
    }

    protected Day15(String input) {
        super(DAY, input);
    }

    public static void main(String[] args) {
//        new Day15().printParts(1456590L, 1489116L);
//        new Day15(testInput1()).printPart1(2028L);
//        new Day15(getInput1_1()).printPart1(10092L);
//        new Day15(testInput2()).printPart2(105L);
        new Day15(getInput1_1()).printPart2(9021L);
//        new Day15(testInput2()).printPart2(618L);
    }

    @Override
    protected Object part1() {
        String[] split = day().split("\n\n");
        Grid grid = new Grid(split[0]);
        String moves = split[1].replace("\n", "");
        Grid resultGrid = processMoves(grid, moves);
        return resultGrid.getLocAndValues().stream().
                filter(e -> e.getSecond() == 'O')
                .mapToLong(e -> e.getFirst().row() * 100 + e.getFirst().col()).sum();
    }

    @Override
    protected Object part2() {
        String[] split = day().split("\n\n");
        Grid grid = new Grid(split[0]);
        Grid doubleGrid = generateDoubleGrid(grid);
        Grid resultGrid = processMovesDouble(doubleGrid, split[1].replace("\n", ""));
        return resultGrid.getLocAndValues().stream().
                filter(e -> e.getSecond() == '[')
                .mapToLong(e -> e.getFirst().row() * 100 + e.getFirst().col()).sum();
    }

    private Grid processMovesDouble(Grid grid, String moves) {
        Loc robot = grid.getLocOf('@');
        for ( char c : moves.toCharArray()) {
            Direction direction = Direction.of(c);
            Set<Loc> boxesToMove = getBoxesToMove(grid, robot, direction);
            if(!boxesToMove.isEmpty()) {
                robot = robot.move(direction);
                moveAllBoxes(grid, boxesToMove, direction);
            }
            System.out.println("Moving " + direction);
            grid.print();
        }

        grid.print();
        return grid;
    }

    private void moveAllBoxes(Grid grid, Set<Loc> boxes, Direction direction) {
        Set<Pair<Loc, Character>> boxesMoved = boxes.stream()
                .map(box -> new Pair<>(box.move(direction), grid.get(box))).collect(Collectors.toSet());
        boxes.forEach(box -> grid.set(box, '.'));
        boxesMoved.forEach(pair -> grid.set(pair.left(), pair.right()));
    }

    private static Set<Loc> getBoxesToMove(Grid grid, Loc robot, Direction direction) {
        Set<Loc> allBoxes = new HashSet<>();
        Set<Loc> current = new HashSet<>();
        current.add(robot);
        while (true) {
            Set<Loc> next = new HashSet<>();
            if (current.stream().anyMatch(l -> grid.get(l) == '#')) {
                return Set.of();
            }
            allBoxes.addAll(current);
            if(direction == LEFT && current.size() > 1) {
                Long minCol = current.stream().mapToLong(Loc::col).min().getAsLong();
                current = current.stream().filter(l -> l.col() == minCol).findFirst().stream().collect(Collectors.toSet());
            }
            if(direction == Direction.RIGHT && current.size() > 1) {
                Long maxCol = current.stream().mapToLong(Loc::col).max().getAsLong();
                current = current.stream().filter(l -> l.col() == maxCol).findFirst().stream().collect(Collectors.toSet());
            }
            if (current.isEmpty()) {
                return allBoxes;
            }
            for (Loc loc : current) {
                Loc nextLoc = loc.move(direction);
                char nextLocChar = grid.get(nextLoc);
                if(nextLocChar != '.') {
                    next.add(nextLoc);
                }
                if (nextLocChar == '[') {
                    next.add(nextLoc.add(Loc.of(0, 1)));
                } else if (nextLocChar == ']') {
                    next.add(nextLoc.add(Loc.of(0, -1)));
                }
            }
            current = next;
        }
    }

    private Grid generateDoubleGrid(Grid grid) {
        Grid doubleGrid = new Grid(grid.width() * 2, grid.height(), '.');
        grid.getLocAndValues()
                .forEach(e -> {
                    Loc loc = e.getFirst();
                    Loc loc1 = loc.add(Loc.of(0, loc.col()));
                    Loc loc2 = loc1.add(Loc.of(0, 1));
                    if (e.getSecond() == 'O') {
                        doubleGrid.set(loc1, '[');
                        doubleGrid.set(loc2, ']');
                    } else if (e.getSecond() == '@') {
                        doubleGrid.set(loc1, '@');
                        doubleGrid.set(loc2, '.');
                    }
                    else {
                        doubleGrid.set(loc1, e.getSecond());
                        doubleGrid.set(loc2, e.getSecond());
                    }
                });
        return doubleGrid;
    }

    private Grid processMoves(Grid grid, String moves) {
        Loc robot = grid.getLocOf('@');
        for ( char c : moves.toCharArray()) {
            switch(c) {
                case '^':
                    Loc freeUp = findFreeLoc(grid, robot, Direction.UP);
                    if(freeUp != null) {
                        grid.set(robot, '.');
                        robot = robot.move(Direction.UP);
                        grid.set(robot, '@');
                        if(grid.get(freeUp) != '@') {
                            grid.set(freeUp, 'O');
                        }
                    }
                    break;
                case 'v':
                    Loc freeDown = findFreeLoc(grid, robot, Direction.DOWN);
                    if(freeDown != null) {
                        grid.set(robot, '.');
                        robot = robot.move(Direction.DOWN);
                        grid.set(robot, '@');
                        if(grid.get(freeDown) != '@') {
                            grid.set(freeDown, 'O');
                        }
                    }
                    break;
                case '<':
                    Loc freeLeft = findFreeLoc(grid, robot, LEFT);
                    if(freeLeft != null) {
                        grid.set(robot, '.');
                        robot = robot.move(LEFT);
                        grid.set(robot, '@');
                        if(grid.get(freeLeft) != '@') {
                            grid.set(freeLeft, 'O');
                        }
                    }
                    break;
                case '>':
                    Loc freeRight = findFreeLoc(grid, robot, Direction.RIGHT);
                    if(freeRight != null) {
                        grid.set(robot, '.');
                        robot = robot.move(Direction.RIGHT);
                        grid.set(robot, '@');
                        if(grid.get(freeRight) != '@') {
                            grid.set(freeRight, 'O');
                        }
                    }
                    break;
            }

        }
        return grid;
    }

    private Loc findFreeLoc(Grid grid, Loc robot, Direction direction) {
        Loc newLoc = Loc.of(robot.row(), robot.col());
        while(grid.get(newLoc) != '.') {
            newLoc = newLoc.move(direction);
            if(grid.get(newLoc) == '#') {
                return null;
            }
        }
        return newLoc;
    }

    private static String testInput1() {
        return "########\n" +
                "#..O.O.#\n" +
                "##@.O..#\n" +
                "#...O..#\n" +
                "#.#.O..#\n" +
                "#...O..#\n" +
                "#......#\n" +
                "########\n" +
                "\n" +
                "<^^>>>vv<v>>v<<";
    }

    private static String testInput1_2() {
        return "########\n" +
                "#..O.O.#\n" +
                "#..O..#\n" +
                "#O#.O..#\n" +
                "#O#.O..#\n" +
                "#.@.O..#\n" +
                "#......#\n" +
                "########\n" +
                "\n" +
                "<v^^";
    }

    private static String getInput1_1() {
        return "##########\n" +
                "#..O..O.O#\n" +
                "#......O.#\n" +
                "#.OO..O.O#\n" +
                "#..O@..O.#\n" +
                "#O#..O...#\n" +
                "#O..O..O.#\n" +
                "#.OO.O.OO#\n" +
                "#....O...#\n" +
                "##########\n" +
                "\n" +
                "<vv>^<v^>v>^vv^v>v<>v^v<v<^vv<<<^><<><>>v<vvv<>^v^>^<<<><<v<<<v^vv^v>^\n" +
                "vvv<<^>^v^^><<>>><>^<<><^vv^^<>vvv<>><^^v>^>vv<>v<<<<v<^v>^<^^>>>^<v<v\n" +
                "><>vv>v^v^<>><>>>><^^>vv>v<^^^>>v^v^<^^>v^^>v^<^v>v<>>v^v^<v>v^^<^^vv<\n" +
                "<<v<^>>^^^^>>>v^<>vvv^><v<<<>^^^vv^<vvv>^>v<^^^^v<>^>vvvv><>>v^<<^^^^^\n" +
                "^><^><>>><>^^<<^^v>>><^<v>^<vv>>v>>>^v><>^v><<<<v>>v<v<v>vvv>^<><<>^><\n" +
                "^>><>^v<><^vvv<^^<><v<<<<<><^v<<<><<<^^<v<^^^><^>>^<v^><<<^>>^v<v^v<v^\n" +
                ">^>>^v>vv>^<<^v<>><<><<v<<v><>v<^vv<<<>^^v^>^^>>><<^v>>v^v><^^>>^<>vv^\n" +
                "<><^^>^^^<><vvvvv^v<v<<>^v<v>v<<^><<><<><<<^^<<<^<<>><<><^^^>^^<>^>v<>\n" +
                "^^>vv<^v^v<vv>^<><v<^v>^^^>>>^^vvv^>vvv<>>>^<^>>>>>^<<^v>^vvv<>^<><<v>\n" +
                "v^^>>><<^^<>>^v^<v^vv<>v^<<>^<^v^v><^<<<><<^<v><v<>vv>>v><v^<vv<>v^<<^";
    }

    private static String testInput2() {
        return "#######\n" +
                "#...#.#\n" +
                "#.....#\n" +
                "#..OO@#\n" +
                "#..O..#\n" +
                "#.....#\n" +
                "#######\n" +
                "\n" +
                "<vv<<^^<<^^";
    }
}
