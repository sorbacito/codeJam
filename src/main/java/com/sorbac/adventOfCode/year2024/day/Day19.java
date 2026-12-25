package com.sorbac.adventOfCode.year2024.day;

import com.sorbac.adventOfCode.year2024.Day2024;

import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Day19 extends Day2024 {
    private static final int DAY = Integer.parseInt(Day19.class.getSimpleName().replaceFirst("Day", ""));

    protected Day19() {
        super(DAY);
    }

    protected Day19(String input) {
        super(DAY, input);
    }

    public static void main(String[] args) {
        new Day19().printParts(302L);
//        new Day19(testInput1()).printPart1(6L);
        new Day19(testInput2()).printPart2(16L); // 2 + 1 + 4 + 6 + 1 + 2
    }

    @Override
    protected Object part1() {
        String[] split = day().split("\n\n");
        List<String> towels = Arrays.stream(split[0].split(", ")).toList();
        List<String> designs = Arrays.stream(split[1].split("\n")).toList();
        return designs.stream().map(d -> isValid(d, towels)).filter(b -> b).count();
    }

    private boolean isValid(String design, List<String> towels) {
        Deque<String> stack = new LinkedList<>();
        Set<String> current = new HashSet<>(towels);
        while(!current.isEmpty()) {
            Set<String> newC = new HashSet<>();
            for (String cur : current) {
                for(String t : towels) {
                    String nextTry = cur + t;
                    if (design.equals(nextTry)) {
                        return true;
                    }
                    if (design.startsWith(nextTry)) {
                        newC.add(nextTry);
                    }
                }
            }
            current = newC;
        }
        return false;
    }
    
    @Override
    protected Object part2() {
        String[] split = day().split("\n\n");
        List<String> towels = Arrays.stream(split[0].split(", ")).toList();
        List<String> designs = Arrays.stream(split[1].split("\n")).toList();
        long max = designs.stream().mapToLong(String::length).max().orElseThrow();
        Map<String, Long> counts = new HashMap<>();
        List<Long> results = designs.stream().mapToLong(d -> countPossibleWays(d, towels, counts)).boxed().toList();
        return results.stream().mapToLong(Long::longValue).sum();
    }

    private Long countPossibleWays(String design, List<String> towels, Map<String, Long> counts) {
        if(design.isEmpty()) {
            return 1L;
        }
        if(counts.containsKey(design)) {
            return counts.get(design);
        }
        long count = 0;
        for (String towel : towels) {
            if (design.startsWith(towel)) {
                count += countPossibleWays(design.substring(towel.length()), towels, counts);
            }
        }
        counts.put(design, count);
        return count;
    }

    private static String testInput1() {
        return "r, wr, b, g, bwu, rb, gb, br\n" +
                "\n" +
                "brwrr\n" +
                "bggr\n" +
                "gbbr\n" +
                "rrbgbr\n" +
                "ubwu\n" +
                "bwurrg\n" +
                "brgr\n" +
                "bbrgwb";
    }

    private static String testInput2() {
        return testInput1();
    }
}
