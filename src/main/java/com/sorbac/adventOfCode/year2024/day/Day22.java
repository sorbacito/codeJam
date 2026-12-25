package com.sorbac.adventOfCode.year2024.day;

import com.sorbac.adventOfCode.common.Pair;
import com.sorbac.adventOfCode.year2024.Day2024;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Day22 extends Day2024 {
    private static final int DAY = Integer.parseInt(Day22.class.getSimpleName().replaceFirst("Day", ""));
    private int generations;

    protected Day22(int generations) {
        super(DAY);
        this.generations = generations;
    }

    protected Day22(String input, int generations) {
        super(DAY, input);
        this.generations = generations;
    }

    public static void main(String[] args) {
        new Day22(2000).printParts(13185239446L, 1501L);
        new Day22("123", 10).printPart1(5908254L);
        new Day22(testInput1(), 2000).printPart1(37327623L);
        new Day22("123", 9).printPart2(6L);
        new Day22(testInput2(), 2000).printPart2(24L);
    }

    @Override
    protected Object part1() {
        return dayStreamLines().map(Long::parseLong).mapToLong(l -> calculateGeneration(l, generations).getLast()).sum();
    }

    @Override
    protected Object part2() {
        List<Map<List<Long>, Long>> buyerPrices = dayStreamLines().map(Long::parseLong)
                .map(l -> calculateGeneration(l, generations))
                .map(gens -> new Pair<>(gens, createDiffs(gens)))
                .map(secretDifs -> {
                    Map<List<Long>, Long> bananaPrices = new HashMap<>();
                    for (int i = 5; i <= secretDifs.getSecond().size(); i++) {
                        List<Long> subList = secretDifs.getSecond().subList(i - 4, i);
                        long price = secretDifs.getFirst().get(i - 1) % 10;
                        bananaPrices.putIfAbsent(subList, price);
                    }
                    return bananaPrices;
                }).toList();
        Set<List<Long>> monkeyInstructions = buyerPrices.stream().map(Map::keySet).flatMap(Set::stream).collect(Collectors.toSet());
        Map<List<Long>, Long> results = monkeyInstructions.stream()
                .map(ins -> new Pair<>(ins, buyerPrices.stream().filter(m -> m.containsKey(ins)).mapToLong(buyer -> buyer.get(ins)).sum()))
                .collect(Collectors.toMap(Pair::getFirst, Pair::getSecond));
        return results.values().stream().mapToLong(Long::longValue).max().getAsLong();
    }

    private List<Long> createDiffs(List<Long> gens) {
        ArrayList<Long> diffs = new ArrayList<>(IntStream.range(1, gens.size())
                .mapToObj(i -> (gens.get(i) % 10) - (gens.get(i - 1) % 10))
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll));
        diffs.addFirst(null);
        return diffs;
    }

    private List<Long> calculateGeneration(long secret, int generations) {
        List<Long> secrets = new ArrayList<>();
        secrets.add(secret);
        for (int i = 0; i < generations; i++) {
            // First
            secret = prune(mix(secret, secret * 64));
            // Second
            secret = prune(mix(secret, secret / 32));
            // Third
            secret = prune(mix(secret, secret * 2048));
            secrets.add(secret);
        }
        return secrets;
    }

    private long prune(long secret) {
        return secret % 16777216;
    }

    private long mix(long secret, long value) {
        return secret ^ value;
    }

    private static String testInput1() {
        return "1\n" +
                "10\n" +
                "100\n" +
                "2024";
    }

    private static String testInput2() {
        return testInput1();
    }
}
