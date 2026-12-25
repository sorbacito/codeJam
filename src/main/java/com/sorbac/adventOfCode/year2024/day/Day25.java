package com.sorbac.adventOfCode.year2024.day;

import com.sorbac.adventOfCode.common.Pair;
import com.sorbac.adventOfCode.year2024.Day2024;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Day25 extends Day2024 {
    private static final int DAY = Integer.parseInt(Day25.class.getSimpleName().replaceFirst("Day", ""));

    protected Day25() {
        super(DAY);
    }

    protected Day25(String input) {
        super(DAY, input);
    }

    public static void main(String[] args) {
        new Day25().printParts();
        new Day25(testInput1()).printPart1(3);
//        new Day25(testInput2()).printPart2(2);
    }

    @Override
    protected Object part1() {
        List<List<Long>> keys = Arrays.stream(day().split("\n\n")).filter(Day25::isKey).map(Day25::readKeyOrLock).toList();
        List<List<Long>> locks = Arrays.stream(day().split("\n\n")).filter(Day25::isLock).map(Day25::readKeyOrLock).toList();

        Set<Pair<List<Long>, List<Long>>> keysForLock = new HashSet<>();
        for(List<Long> key : keys) {
            for(List<Long> lock : locks) {
                if(keyOpensLock(key, lock)) {
                    keysForLock.add(new Pair<>(key, lock));
                }
            }
        }
        return keysForLock.size();
    }

    private boolean keyOpensLock(List<Long> key, List<Long> lock) {
        for (int i = 0; i < key.size(); i++) {
            if(key.get(i) + lock.get(i) > 5) {
                return false;
            }
        }
        return true;
    }

    private static List<Long> readKeyOrLock(String key) {
        String[] split = key.split("\n");
        List<Long> pinValues = new ArrayList<>();
        for(int pin = 0; pin < split[0].length(); pin++) {
            long value = 0;
            for(int row = 0; row < split.length; row++) {
                if(split[row].charAt(pin) == '#') {
                    value++;
                }
            }
            pinValues.add(value - 1);
        }
        return pinValues;
    }

    private static boolean isLock(String input) {
        input = input.replace("\n", "");
        return input.startsWith("#".repeat(5)) && input.endsWith(".".repeat(5));
    }

    private static boolean isKey(String input) {
        input = input.replace("\n", "");
        return input.startsWith(".".repeat(5)) && input.endsWith("#".repeat(5));
    }

    @Override
    protected Object part2() {
        return null;
    }

    private static String testInput1() {
        return "#####\n" +
                ".####\n" +
                ".####\n" +
                ".####\n" +
                ".#.#.\n" +
                ".#...\n" +
                ".....\n" +
                "\n" +
                "#####\n" +
                "##.##\n" +
                ".#.##\n" +
                "...##\n" +
                "...#.\n" +
                "...#.\n" +
                ".....\n" +
                "\n" +
                ".....\n" +
                "#....\n" +
                "#....\n" +
                "#...#\n" +
                "#.#.#\n" +
                "#.###\n" +
                "#####\n" +
                "\n" +
                ".....\n" +
                ".....\n" +
                "#.#..\n" +
                "###..\n" +
                "###.#\n" +
                "###.#\n" +
                "#####\n" +
                "\n" +
                ".....\n" +
                ".....\n" +
                ".....\n" +
                "#....\n" +
                "#.#..\n" +
                "#.#.#\n" +
                "#####\n";
    }

    private static String testInput2() {
        return testInput1();
    }
}
