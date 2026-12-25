package com.sorbac.adventOfCode.year2025.day;

import com.sorbac.adventOfCode.common.Loc3D;
import com.sorbac.adventOfCode.common.Pair;
import com.sorbac.adventOfCode.year2025.Day2025;

import java.util.*;
import java.util.stream.IntStream;

public class Day8 extends Day2025 {
    private static final int DAY = Integer.parseInt(Day8.class.getSimpleName().replaceFirst("Day", ""));

    protected Day8() {
        super(DAY);
    }

    protected Day8(String input) {
        super(DAY, input);
    }

    public static void main(String[] args) {
        new Day8().setArgument(1000).printParts();
        new Day8(testInput1()).setArgument(10).printPart1(40);
        new Day8(testInput2()).printPart2(25272L);
    }

    @Override
    protected Object part1() {
        int connections = (int) getArgument();
        List<Loc3D> boxes = dayStreamLongs(",").map(l -> new Loc3D(l.get(0), l.get(1), l.get(2))).toList();
        List<Pair<Loc3D, Loc3D>> smallestDist =
                IntStream.range(0, boxes.size())
                        .boxed()
                        .flatMap(i -> IntStream.range(i + 1, boxes.size())
                                .boxed()
                                .map(j -> new Pair<>(boxes.get(i), boxes.get(j)))
                        )
                        .sorted(Comparator.comparingLong(p -> p.getFirst().distanceSquared(p.getSecond())))
                        .toList();
        List<Set<Loc3D>> circuits = new ArrayList<>();
        for (int j = 0; j < connections; j++) {
            List<Integer> inSets = new ArrayList<>();
            Pair<Loc3D, Loc3D> pair = smallestDist.get(j);
            for (int i = 0; i < circuits.size(); i++) {
                Set<Loc3D> group = circuits.get(i);
                if (group.contains(pair.getFirst()) || group.contains(pair.getSecond())) {
                    inSets.add(i);
                }
            }
            if (inSets.size() == 2) {
                Set<Loc3D> set1 = circuits.get(inSets.get(0));
                Set<Loc3D> set2 = circuits.get(inSets.get(1));
                set1.addAll(set2);
                set2.clear();
            } else if (inSets.size() == 1) {
                Set<Loc3D> set = circuits.get(inSets.getFirst());
                int groupSize = set.size();
                set.add(pair.getFirst());
                set.add(pair.getSecond());
            } else {
                Set<Loc3D> group = new HashSet<>();
                group.add(pair.getFirst());
                group.add(pair.getSecond());
                circuits.add(group);
            }
        }
        List<Integer> sorted = circuits.stream().mapToInt(Set::size).boxed().sorted(Comparator.reverseOrder()).toList();
        return sorted.stream().limit(3).reduce(1, (a, b) -> a * b);
    }

    @Override
    protected Object part2() {
        List<Loc3D> boxes = dayStreamLongs(",").map(l -> new Loc3D(l.get(0), l.get(1), l.get(2))).toList();
        List<Pair<Loc3D, Loc3D>> smallestDist =
                IntStream.range(0, boxes.size())
                        .boxed()
                        .flatMap(i -> IntStream.range(i + 1, boxes.size())
                                .boxed()
                                .map(j -> new Pair<>(boxes.get(i), boxes.get(j)))
                        )
                        .sorted(Comparator.comparingLong(p -> p.getFirst().distanceSquared(p.getSecond())))
                        .toList();
        List<Set<Loc3D>> circuits = new ArrayList<>();
        int j = 0;
        Pair<Loc3D, Loc3D> pair = null;
        while (circuits.size() != 1 || circuits.getFirst().size() != boxes.size()) {
            List<Integer> inSets = new ArrayList<>();
            pair = smallestDist.get(j++);
            for (int i = 0; i < circuits.size(); i++) {
                Set<Loc3D> group = circuits.get(i);
                if (group.contains(pair.getFirst()) || group.contains(pair.getSecond())) {
                    inSets.add(i);
                }
            }
            if (inSets.size() == 2) {
                Set<Loc3D> set1 = circuits.get(inSets.get(0));
                Set<Loc3D> set2 = circuits.get(inSets.get(1));
                set1.addAll(set2);
                set2.clear();
            } else if (inSets.size() == 1) {
                Set<Loc3D> set = circuits.get(inSets.getFirst());
                int groupSize = set.size();
                set.add(pair.getFirst());
                set.add(pair.getSecond());
            } else {
                Set<Loc3D> group = new HashSet<>();
                group.add(pair.getFirst());
                group.add(pair.getSecond());
                circuits.add(group);
            }
            circuits.removeIf(Set::isEmpty);
        }
        return pair.getFirst().x() * pair.getSecond().x();
    }

    private static String testInput1() {
        return "162,817,812\n" +
                "57,618,57\n" +
                "906,360,560\n" +
                "592,479,940\n" +
                "352,342,300\n" +
                "466,668,158\n" +
                "542,29,236\n" +
                "431,825,988\n" +
                "739,650,466\n" +
                "52,470,668\n" +
                "216,146,977\n" +
                "819,987,18\n" +
                "117,168,530\n" +
                "805,96,715\n" +
                "346,949,466\n" +
                "970,615,88\n" +
                "941,993,340\n" +
                "862,61,35\n" +
                "984,92,344\n" +
                "425,690,689\n";
    }

    private static String testInput2() {
        return testInput1();
    }
}
