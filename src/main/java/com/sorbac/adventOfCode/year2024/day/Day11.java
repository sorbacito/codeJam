package com.sorbac.adventOfCode.year2024.day;

import com.sorbac.adventOfCode.common.Pair;
import com.sorbac.adventOfCode.util.AoCUtils;
import com.sorbac.adventOfCode.year2024.Day2024;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import static com.sorbac.adventOfCode.util.AoCUtils.numberOfDigits;

public class Day11 extends Day2024 {
    private static final int DAY = Integer.parseInt(Day11.class.getSimpleName().replaceFirst("Day", ""));
    private Map<Pair<Long, Long>, Long> cache;

    protected Day11() {
        super(DAY);
    }

    protected Day11(String input) {
        super(DAY, input);
    }

    public static void main(String[] args) {
//        new Day11().printParts(186203, 221291560078593);
//        new Day11("0 1 10 99 999").printPart1("1 2024 1 0 9 9 2021976");
        new Day11("125 17").printPart1(55312);
//        new Day11(testInput2()).printPart2(2);
    }

    private static String testInput1() {
        return null;
    }

    private String testInput2() {
        return testInput1();
    }

    @Override
    protected Object part1() {
        List<Long> stones = dayStreamLongs().flatMap(List::stream).toList();
        List<Long> stonesAfter = applyRules(stones, 25);
        return stonesAfter.size();
    }

    @Override
    protected Object part2() {
        cache = new HashMap<>();
        LinkedList<Pair<Long, Long>> stones = new LinkedList<>(dayStreamLongs().flatMap(List::stream).map(v -> new Pair<>(v, 75L)).toList());
        return countAfterApplyRules(stones);
    }

    private Long countAfterApplyRules(LinkedList<Pair<Long, Long>> stones) {
        long result = 0;
        while(!stones.isEmpty()) {
            Pair<Long, Long> stone = stones.poll();
            Pair<Long, Long> key = new Pair<>(stone.getFirst(), stone.getSecond());
            if (cache.containsKey(key)) {
                result += cache.get(key);
            } else {
                if (stone.getSecond() == 0) {
                    result += 1;
                    cache.put(key, 1L);
                    continue;
                }
                List<Long> stonesAfter = applyRules(List.of(stone.getFirst()));
                if (stonesAfter.stream().allMatch(v -> cache.containsKey(new Pair<>(v, stone.getSecond() - 1)))) {
                    long res = stonesAfter.stream().mapToLong(v -> cache.get(new Pair<>(v, stone.getSecond() - 1))).sum();
                    result += res;
                    cache.put(key, res);
                } else {
                    for (Long v : stonesAfter) {
                        stones.addFirst(new Pair<>(v, stone.getSecond() - 1));
                    }
                }
            }
        }
        return result;
    }

    private List<Long> applyRules(List<Long> stones, int i) {
        List<Long> result = new ArrayList<>(stones);
        for(int j = 0; j < i; j++) {
            result = applyRules(result);
        }
        return result;
    }

    private List<Long> applyRules(List<Long> input) {
        List<Long> result = new ArrayList<>();
        for (long number : input) {
            int numCount = numberOfDigits(number);
            if (number == 0) {
                result.add(1L);
            } else if (numCount % 2 == 0) {
                List<Long> numbers = splitNumber(number, numCount / 2);
                result.addAll(numbers);
            } else {
                result.add(number * 2024);
            }
        }
        return result;
    }

    private List<Long> splitNumber(long number, int nums) {
        long x = 1;
        for(int i = 0; i < nums; i++) {
            x *= 10;
        }
        return List.of(number / x, number % x);
    }

}
