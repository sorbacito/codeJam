package com.sorbac.adventOfCode.year2024.day;

import com.sorbac.adventOfCode.common.Pair;
import com.sorbac.adventOfCode.common.Tuple;
import com.sorbac.adventOfCode.year2024.Day2024;
import org.jgrapht.alg.clique.PivotBronKerboschCliqueFinder;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleGraph;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Day23 extends Day2024 {
    private static final int DAY = Integer.parseInt(Day23.class.getSimpleName().replaceFirst("Day", ""));

    protected Day23() {
        super(DAY);
    }

    protected Day23(String input) {
        super(DAY, input);
    }

    public static void main(String[] args) {
        new Day23().printParts();
        new Day23(testInput1()).printPart1(7);
        new Day23(testInput2()).printPart2("co,de,ka,ta");
    }

    @Override
    protected Object part1() {
        List<Pair<String, String>> edges = dayStreamLines().map(line -> {
            String[] vertices = line.split("-");
            return new Pair<>(vertices[0], vertices[1]);
        }).toList();
        SimpleGraph<String, DefaultEdge> graph = new SimpleGraph<>(DefaultEdge.class);

        List<String> vertices = new ArrayList<>(edges.stream().flatMap(p -> Stream.of(p.left(), p.right())).collect(Collectors.toSet()));

        vertices.forEach(graph::addVertex);
        edges.forEach(edge -> graph.addEdge(edge.left(), edge.right()));

        Set<Tuple<String, String, String>> triangles = new HashSet<>();
        for(int first = 0; first < vertices.size(); first++) {
            for(int second = first + 1; second < vertices.size(); second++) {
                for(int third = second + 1; third < vertices.size(); third++) {
                    if(graph.containsEdge(vertices.get(first), vertices.get(second)) && graph.containsEdge(vertices.get(second), vertices.get(third)) && graph.containsEdge(vertices.get(third), vertices.get(first))) {
                        triangles.add(new Tuple<>(vertices.get(first), vertices.get(second), vertices.get(third)));
                    }
                }
            }
        }

        List<String> t1 = triangles.stream().map(t -> "," + t.a() + "," + t.b() + "," + t.c()).filter(t -> t.contains(",t")).toList();
        return t1.size();
    }

    @Override
    protected Object part2() {
        List<Pair<String, String>> edges = dayStreamLines().map(line -> {
            String[] vertices = line.split("-");
            return new Pair<>(vertices[0], vertices[1]);
        }).toList();
        SimpleGraph<String, DefaultEdge> graph = new SimpleGraph<>(DefaultEdge.class);

        List<String> vertices = new ArrayList<>(edges.stream().flatMap(p -> Stream.of(p.left(), p.right())).collect(Collectors.toSet()));

        vertices.forEach(graph::addVertex);
        edges.forEach(edge -> graph.addEdge(edge.left(), edge.right()));

        PivotBronKerboschCliqueFinder<String, DefaultEdge> cliqueFinder = new PivotBronKerboschCliqueFinder<>(graph);

        Iterator<Set<String>> maxCliques = cliqueFinder.maximumIterator();
        Set<String> maximumClique = maxCliques.next();
        return maximumClique.stream().sorted().collect(Collectors.joining(","));
    }

    private static String testInput1() {
        return "kh-tc\n" +
                "qp-kh\n" +
                "de-cg\n" +
                "ka-co\n" +
                "yn-aq\n" +
                "qp-ub\n" +
                "cg-tb\n" +
                "vc-aq\n" +
                "tb-ka\n" +
                "wh-tc\n" +
                "yn-cg\n" +
                "kh-ub\n" +
                "ta-co\n" +
                "de-co\n" +
                "tc-td\n" +
                "tb-wq\n" +
                "wh-td\n" +
                "ta-ka\n" +
                "td-qp\n" +
                "aq-cg\n" +
                "wq-ub\n" +
                "ub-vc\n" +
                "de-ta\n" +
                "wq-aq\n" +
                "wq-vc\n" +
                "wh-yn\n" +
                "ka-de\n" +
                "kh-ta\n" +
                "co-tc\n" +
                "wh-qp\n" +
                "tb-vc\n" +
                "td-yn";
    }

    private static String testInput2() {
        return testInput1();
    }
}
