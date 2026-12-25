package com.sorbac.adventOfCode.year2024.day;

import com.sorbac.adventOfCode.common.Grid;
import com.sorbac.adventOfCode.common.Loc;
import com.sorbac.adventOfCode.common.Pair;
import com.sorbac.adventOfCode.year2024.Day2024;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.mapping;
import static java.util.stream.Collectors.toList;

public class Day8 extends Day2024 {
    private static final int DAY = Integer.parseInt(Day8.class.getSimpleName().replaceFirst("Day", ""));

    protected Day8() {
        super(DAY);
    }

    protected Day8(String input) {
        super(DAY, input);
    }

    public static void main(String[] args) {
        new Day8().printParts(222, 884);
        new Day8(testInput()).printPart1(14);
        new Day8(testInput()).printPart2(34);
    }

    private static String testInput() {
        return "............\n" +
                "........0...\n" +
                ".....0......\n" +
                ".......0....\n" +
                "....0.......\n" +
                "......A.....\n" +
                "............\n" +
                "............\n" +
                "........A...\n" +
                ".........A..\n" +
                "............\n" +
                "............";
    }

    @Override
    protected Object part1() {
        Grid grid = new Grid(day());
        Set<Pair<Loc, Character>> antennasGrid = grid.getLocAndValues().stream().filter(pair -> pair.getSecond() != '.').collect(Collectors.toSet());
        Set<Loc> antidotes = calculateAntidotes(antennasGrid, grid);
        return antidotes.size();
    }

    @Override
    protected Object part2() {
        Grid grid = new Grid(day());
        Set<Pair<Loc, Character>> antennasGrid = grid.getLocAndValues().stream().filter(pair -> pair.getSecond() != '.').collect(Collectors.toSet());
        Set<Loc> repeatingAntidotes = calculateRepeatingAntidotes(antennasGrid, grid);
        return repeatingAntidotes.size();
    }

    private Set<Loc> calculateAntidotes(Set<Pair<Loc, Character>> antennasGrid, Grid grid) {
        Map<Character, List<Loc>> mapByChar = antennasGrid.stream().collect(groupingBy(Pair::getSecond, mapping(Pair::getFirst, toList())));
        return mapByChar.values().stream().flatMap(charLocs -> charLocs.stream().flatMap(loc ->
            charLocs.stream().filter(loc2 -> !loc.equals(loc2)).flatMap(loc2 -> {
                Set<Loc> antidotes = new HashSet<>();
                Loc diff = loc2.subtract(loc);
                antidotes.add(loc.subtract(diff));
                antidotes.add(loc2.add(diff));
                return antidotes.stream();
            })
        )).filter(grid::isInGrid)
            .collect(Collectors.toSet());
    }

    private Set<Loc> calculateRepeatingAntidotes(Set<Pair<Loc, Character>> antennas, Grid grid) {
        Map<Character, List<Loc>> antennasByType = antennas.stream().collect(groupingBy(Pair::getSecond, mapping(Pair::getFirst, toList())));
        return antennasByType.values().stream().flatMap(locs -> locs.stream().flatMap(loc ->
            locs.stream().flatMap(loc2 -> {
                Set<Loc> antidotes = new HashSet<>();
                if (!loc.equals(loc2)) {
                    Loc diff = loc2.subtract(loc);
                    Loc locNew1 = loc.add(diff);
                    while(grid.isInGrid(locNew1)) {
                        antidotes.add(locNew1);
                        locNew1 = locNew1.add(diff);
                    }
                    Loc locNew2 = loc.subtract(diff);
                    while(grid.isInGrid(locNew2)) {
                        antidotes.add(locNew2);
                        locNew2 = locNew2.subtract(diff);
                    }
                    antidotes.add(loc);
                    antidotes.add(loc2);
                }
                return antidotes.stream();
            })
        )).collect(Collectors.toSet());
    }
}
