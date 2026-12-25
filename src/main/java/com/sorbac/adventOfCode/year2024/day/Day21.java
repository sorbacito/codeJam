package com.sorbac.adventOfCode.year2024.day;

import com.sorbac.adventOfCode.common.Direction;
import com.sorbac.adventOfCode.common.Grid;
import com.sorbac.adventOfCode.common.Pair;
import com.sorbac.adventOfCode.common.Tuple;
import com.sorbac.adventOfCode.year2024.Day2024;
import org.jgrapht.Graph;
import org.jgrapht.GraphPath;
import org.jgrapht.alg.shortestpath.AllDirectedPaths;
import org.jgrapht.graph.SimpleDirectedGraph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Day21 extends Day2024 {
    private static final int DAY = Integer.parseInt(Day21.class.getSimpleName().replaceFirst("Day", ""));

    private final char[][] numericKeypad = new char[][]{
            {'7', '8', '9'},
            {'4', '5', '6'},
            {'1', '2', '3'},
            {' ', '0', 'A'}
    };
    private final Graph<Character, String> numKeypad = createKeypad(new Grid(numericKeypad));

    private final char[][] directionalKeypad = new char[][]{
            {' ', '^', 'A'},
            {'<', 'v', '>'},
    };
    private final Graph<Character, String> dirKeypad = createKeypad(new Grid(directionalKeypad));
    private final AllDirectedPaths<Character, String> dirKeypadAllPaths = new AllDirectedPaths<>(dirKeypad);
    private final AllDirectedPaths<Character, String> numKeypadAllPaths = new AllDirectedPaths<>(numKeypad);

    protected Day21() {
        super(DAY);
    }

    protected Day21(String input) {
        super(DAY, input);
    }

    public static void main(String[] args) {
        new Day21().printParts(109758L);
//        new Day21(testInput1()).printPart1(126384L);
//        new Day21(testInput2()).printPart2(2);
    }

    @Override
    protected Object part1() {
        return solve(2);
    }

    @Override
    protected Object part2() {
        return solve(25);
    }

    private long solve(int numberOfRobots) {
        Map<Tuple<Character, Character,Integer>, Long> cache = new HashMap<>();
        List<Pair<String, Long>> pathsForCodes = dayStreamLines()
                .map(keypadCode -> new Pair<>(keypadCode, generateShortestButtonSequences(numKeypadAllPaths, keypadCode)))
                .map(p -> new Pair<>(p.getFirst(), p.getSecond().stream()
                        .mapToLong(s -> calculateMinDirPushes(s, numberOfRobots, cache))
                        .min().getAsLong()))
                .toList();

        return pathsForCodes.stream()
                .map(p -> new Pair<>(getNumericPart(p.getFirst()),
                        p.getSecond())).toList().stream()
                .mapToLong(seqPair -> seqPair.getFirst() * seqPair.getSecond())
                .sum();
    }

    public long calculateMinDirPushes(String s, int level, Map<Tuple<Character, Character, Integer>, Long> cache) {
        char current = 'A';

        long sum = 0;
        for(char next : s.toCharArray()) {
            sum += shortestDirectionsPath(current, next, level, cache);
            current = next;
        }
        return sum;
    }

    public Long shortestDirectionsPath(Character c1, Character c2, int level, Map<Tuple<Character, Character, Integer>, Long> cache) {
        if (cache.containsKey(new Tuple<>(c1, c2, level))) {
            return cache.get(new Tuple<>(c1, c2, level));
        }

        List<String> allShortestPaths = getAllShortestPaths(dirKeypadAllPaths, c2, c1).stream()
                .map(l -> l.stream().map(String::valueOf).collect(Collectors.joining()))
                .map(s -> s + "A")
                .toList();
        if (level == 1) {
            long res = allShortestPaths.getFirst().length();
            cache.put(new Tuple<>(c1, c2, level), res);
            return res;
        }

        List<Long> shortestResults = allShortestPaths.stream()
                .mapToLong(path -> calculateMinDirPushes(path, level - 1, cache)).boxed().toList();
        long result = shortestResults.stream().mapToLong(Long::longValue).min().getAsLong();

        cache.put(new Tuple<>(c1, c2, level), result);

        return result;
    }

    private long getNumericPart(String second) {
        String number = second.chars().filter(Character::isDigit)
                .dropWhile(c -> c == '0')
                .mapToObj(c -> (char) c).map(String::valueOf)
                .reduce("", String::concat);
        return Long.parseLong(number);
    }

    private List<String> generateShortestButtonSequences(AllDirectedPaths<Character, String> allDirectedPaths, String code) {
        Character current = 'A';
        Set<List<Character>> resultPaths = new HashSet<>();
        resultPaths.add(List.of());

        for(Character next : code.toCharArray()) {
            List<List<Character>> shortestPaths = getAllShortestPaths(allDirectedPaths, next, current);
            Set<List<Character>> newResultPaths = new HashSet<>();
            for(List<Character> path : resultPaths) {
                for(List<Character> sPath : shortestPaths) {
                    List<Character> newPath = new ArrayList<>(Stream.concat(path.stream(), sPath.stream()).toList());
                    newPath.add('A');
                    newResultPaths.add(newPath);
                }
            }
            resultPaths = newResultPaths;
            current = next;
        }
        List<String> result = resultPaths.stream()
                .map(list -> list.stream().map(String::valueOf).reduce("", String::concat))
                .toList();
        return result;
    }

    private static List<List<Character>> getAllShortestPaths(AllDirectedPaths<Character, String> allDirectedPaths, Character next, Character current) {
        List<GraphPath<Character, String>> allPaths = allDirectedPaths.getAllPaths(current, next, true, null);
        List<List<Character>> shortestPaths = allPaths.stream()
                .map(p -> p.getEdgeList().stream().map(edge -> edge.charAt(1)).toList()).toList();
        int shortestPathSize = shortestPaths.stream().mapToInt(List::size).min().getAsInt();
        shortestPaths = shortestPaths.stream().filter(p -> p.size() == shortestPathSize).toList();
        return shortestPaths;
    }
    // Count the weight of the path, where the weight is the number of characters changes in the path

    private Integer getPathWeight(List<Character> path) {
        int weight = 0;
        for (int i = 0; i < path.size() - 1; i++) {
            weight += path.get(i) == path.get(i + 1) ? 0 : 1;
        }
        return weight;
    }

    private static Graph<Character, String> createKeypad(Grid grid) {
        Graph<Character, String> graph = new SimpleDirectedGraph<>(String.class);
        Set<Character> buttons = grid.getCharStream().filter(c -> c != ' ').mapToObj(c -> (char) c).collect(Collectors.toSet());
        grid.getGraphVertices(buttons).forEach(loc -> graph.addVertex(grid.get(loc)));

        grid.getGraphEdges(buttons, Direction.streamOfValues().collect(Collectors.toSet())).forEach(tuple -> {
            char originVertex = grid.get(tuple.a());
            char targetVertex = grid.get(tuple.b());
            String edge = String.valueOf(new char[] {originVertex, tuple.c().toChar(), targetVertex} );
            graph.addEdge(originVertex, targetVertex, edge);
        });
        return graph;
    }

    private static String testInput1() {
        return "029A\n" +
                "980A\n" +
                "179A\n" +
                "456A\n" +
                "379A";
    }

    private static String testInput2() {
        return testInput1();
    }
}
