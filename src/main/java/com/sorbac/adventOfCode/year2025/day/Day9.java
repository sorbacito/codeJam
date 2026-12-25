package com.sorbac.adventOfCode.year2025.day;

import com.sorbac.adventOfCode.common.Grid;
import com.sorbac.adventOfCode.common.Loc;
import com.sorbac.adventOfCode.common.Pair;
import com.sorbac.adventOfCode.year2025.Day2025;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Day9 extends Day2025 {
    private static final int DAY = Integer.parseInt(Day9.class.getSimpleName().replaceFirst("Day", ""));

    protected Day9() {
        super(DAY);
    }

    protected Day9(String input) {
        super(DAY, input);
    }

    public static void main(String[] args) {
//        new Day9().printParts();
        new Day9(testInput1()).printPart1(50l);
        new Day9(testInput2()).printPart2(24l);
    }

    @Override
    protected Object part1() {
        List<Loc> list = dayStreamLongs(",").map(l -> new Loc(l.get(0), l.get(1))).toList();
        List<Pair<Loc, Loc>> pairs = createPairs(list);
        return pairs.stream().mapToLong(this::square).boxed().sorted(Comparator.reverseOrder()).findFirst().get();
    }

    @NotNull
    private static List<Pair<Loc, Loc>> createPairs(List<Loc> list) {
        return IntStream.range(0, list.size())
                .boxed()
                .flatMap(i -> IntStream.range(i + 1, list.size())
                        .boxed()
                        .map(j -> new Pair<>(list.get(i), list.get(j)))
                )
                .toList();
    }

    private long square(Pair<Loc, Loc> p) {
        return Math.abs(p.getFirst().x() - p.getSecond().x() + 1) * Math.abs(p.getFirst().y() - p.getSecond().y() + 1);
    }

    @Override
    protected Object part2() {
        List<Loc> list = dayStreamLongs(",").map(l -> new Loc(l.get(0), l.get(1))).toList();
        List<Pair<Loc, Loc>> pairs = createPairs(list);
        List<Loc> newList = new ArrayList<>(list);
        newList.add(list.get(0));
        List<Pair<Loc, Loc>> lines = IntStream.range(1, newList.size()).mapToObj(i -> new Pair<>(newList.get(i - 1), newList.get(i))).toList();
        List<Pair<Loc, Loc>> horizontalLines = lines.stream().filter(line -> isHorizontal(line)).toList();
        List<Pair<Loc, Loc>> insidePairs = pairs.stream().filter(p -> isRectangleInside(p, horizontalLines)).toList();
        return insidePairs.stream().mapToLong(this::square).boxed()
                .sorted(Comparator.reverseOrder()).findFirst().get();
    }

    private boolean isRectangleInside(Pair<Loc, Loc> p, List<Pair<Loc, Loc>> horizontalLines) {
        return Stream.of(p.getFirst(), p.getSecond(), Loc.of(p.getFirst().x(), p.getSecond().y()), Loc.of(p.getSecond().x(), p.getFirst().y()))
                .allMatch(corner -> {
                    int crossedSides = horizontalLines.stream()
                            .filter(line -> line.getFirst().y() >= corner.y())
                            .filter(line -> Math.min(line.getFirst().x(), line.getSecond().x()) < corner.x() &&
                                    Math.max(line.getFirst().x(), line.getSecond().x()) > corner.x())
                            .collect(Collectors.toSet()).size();
                    return crossedSides % 2 == 0;
        });
    }

    private boolean isHorizontal(Pair<Loc, Loc> line) {
        Loc diff = line.getSecond().subtract(line.getFirst());
        return diff.x() == 0;
    }

    private void fill(Grid grid, Loc inside) {

    }

    private void printGreen(Grid grid, Loc first, Loc second) {
        Loc diff = second.subtract(first);
        if (diff.x() == 0) {
            if (diff.y() > 0) {
                for (int i = 0; i < diff.y() -1; i++) {
                    second = second.up();
                    grid.set(second, 'X');
                }
            }else {
                for(int i = 0; i < Math.abs(diff.y()) - 1; i++) {
                    second = second.down();
                    grid.set(second, 'X');
                }
            }
        } else {
            if (diff.x() > 0) {
                for (int i = 0; i < diff.x() - 1; i++) {
                    second = second.left();
                    grid.set(second, 'X');
                }
            }else {
                for(int i = 0; i < Math.abs(diff.x()) - 1; i++) {
                    second = second.right();
                    grid.set(second, 'X');
                }
            }
        }
    }

    private static String testInput1() {
        return "7,1\n" +
                "11,1\n" +
                "11,7\n" +
                "9,7\n" +
                "9,5\n" +
                "2,5\n" +
                "2,3\n" +
                "7,3";
    }

    private static String testInput2() {
        return testInput1();
    }
}
