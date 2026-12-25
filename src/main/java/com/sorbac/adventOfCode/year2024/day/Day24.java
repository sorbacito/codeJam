package com.sorbac.adventOfCode.year2024.day;

import com.sorbac.adventOfCode.year2024.Day2024;
import org.jgrapht.Graph;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleDirectedGraph;
import org.jgrapht.nio.Attribute;
import org.jgrapht.nio.DefaultAttribute;
import org.jgrapht.nio.dot.DOTExporter;

import java.io.FileWriter;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Day24 extends Day2024 {
    private static final int DAY = Integer.parseInt(Day24.class.getSimpleName().replaceFirst("Day", ""));

    protected Day24() {
        super(DAY);
    }

    protected Day24(String input) {
        super(DAY, input);
    }

    public static void main(String[] args) {
        new Day24().printParts();
        new Day24(testInput1()).printPart1(4L);
        new Day24(testInput1_1()).printPart1(2024L);
//        new Day24(testInput2()).printPart2(2);
    }

    @Override
    protected Object part1() {
        String[] input = day().split("\n\n");
        Map<String, Supplier<Long>> values = Arrays.stream(input[0].split("\n"))
                .map(s -> s.split(": ")).collect(Collectors.toMap(s -> s[0], s -> () -> Long.parseLong(s[1])));
        values.putAll(Arrays.stream(input[1].split("\n"))
                .map(s -> s.split(" -> ")).collect(Collectors.toMap(s -> s[1], s -> createGateSupplier(s[0], values))));
        return getNumberWithStart("z", values);
    }

    @Override
    protected Object part2() {
        String[] input = day().split("\n\n");
        Map<String, Supplier<Long>> values = Arrays.stream(input[0].split("\n"))
                .map(s -> s.split(": ")).collect(Collectors.toMap(s -> s[0], s -> () -> Long.parseLong(s[1])));
        List<String> rules = List.of(input[1].split("\n"));
        List<String> invalidRules = rules.stream().filter(rule -> !isValidRule(rule)).toList();

        values.putAll(rules.stream()
                .map(s1 -> s1.split(" -> ")).collect(Collectors.toMap(s -> s[1], s -> createGateSupplier(s[0], values))));



        long valueX = getNumberWithStart("x", values);
        long valueY = getNumberWithStart("y", values);
        long valueZ = getNumberWithStart("z", values);
        long result = (valueX + valueY) ^ valueZ;
        // 1111111111111110000000000
        // 0 -> 0, 9
        // 1 -> 10, 24
        printAsBinary(result);
        printAsBinary(valueX + valueY);
        // 1010010000100110101001011111011111110011101000
        printAsBinary(valueZ);
        // 1011111011111110000000000
        // x11, kgd
        // 2: tqk, z10
        // 1011111000000100000000000
        // x18, x19
        // 1000010000000000000000000
        // dtr, wsq
        // 1000000000000000000000000
        // hsw, jmh
        // x11, kgd, x18, x19, dtr, wsq, hsw, jmh

        // y18 AND x18 -> z18   nfh XOR nqq -> qgd
        // kgd OR kqf -> z10    sqr XOR mwq -> mwk
        // cvt AND wwp -> z33   wwp XOR cvt -> gqp
        // 1000000000000000000000000
        // y24 XOR x24 -> hsw   y24 OR x24 -> jmh
        printAsBinary(result & valueZ);

        Graph<String, DefaultEdge> graph = new SimpleDirectedGraph<>(DefaultEdge.class);
        values.keySet().forEach(graph::addVertex);
        Map<String, String> vertexLabel = new HashMap<>();
        Map<DefaultEdge, String> edgeLabel = new HashMap<>();
        rules.stream()
                .map(s1 -> s1.split(" -> ")).forEach(s -> {
                    String[] gateDef = s[0].split(" ");
                    vertexLabel.put(s[1], gateDef[1]);
                    DefaultEdge edge1 = graph.addEdge(gateDef[0], s[1]);
                    DefaultEdge edge2 = graph.addEdge(gateDef[2], s[1]);
                    edgeLabel.put(edge1, gateDef[0]);
                    edgeLabel.put(edge2, gateDef[2]);
                });

        DOTExporter<String, DefaultEdge> dotExporter = new DOTExporter<>();
//        dotExporter.setVertexAttributeProvider((v) -> Map.of("label", vertexLabel.get(v)));
//        Writer writer = new StringWriter();
//        dotExporter.exportGraph(graph, writer);
//        System.out.println(writer.toString());

        dotExporter.setVertexIdProvider(v -> v);
        dotExporter.setVertexAttributeProvider(v -> {
                    String operand = vertexLabel.get(v) == null ? "" : "\\n" + vertexLabel.get(v);
                    return Map.of("label", DefaultAttribute.createAttribute(v + operand + "\\n" + values.get(v).get()));
                });
        dotExporter.setEdgeAttributeProvider((e) -> {
            return Map.of("label", DefaultAttribute.createAttribute(values.get(edgeLabel.get(e)).get()));
        });


        try (Writer fileWriter = new FileWriter("graph.dot")) {
            dotExporter.exportGraph(graph, fileWriter);
        } catch (IOException e) {
            e.printStackTrace();
        }

        return Stream.of("z18", "qgd", "z10", "mwk", "z33", "gqp", "hsw", "jmh").sorted().collect(Collectors.joining(","));
    }

    private static boolean isValidRule(String rule) {
        String[] split = rule.split(" -> ");
        String[] gateDef = split[0].split(" ");
        String operand = gateDef[1];
        if(split[1].startsWith("z")) { // z is the result
            return List.of("XOR").contains(operand);
        }
        if(gateDef[0].startsWith("y") || gateDef[2].startsWith("y")) { // is
            return List.of("XOR", "AND").contains(operand);
        }
        return List.of("AND", "OR").contains(operand);
    }

    private void printAsBinary(long result) {
        int pos = 0;
        StringBuilder res = new StringBuilder();
        while(result >= 1L << pos) {
            res.append((result & 1L << pos) > 0 ? "1" : "0");
            pos++;
        }
        System.out.println(res.reverse());
    }

    private static long getNumberWithStart(String start, Map<String, Supplier<Long>> values) {
        return values.entrySet().stream().filter(e -> e.getKey().startsWith(start))
                .mapToLong(e -> e.getValue().get() << Long.parseLong(e.getKey().substring(1))).sum();
    }

    private Supplier<Long> createGateSupplier(String gateDef, Map<String, Supplier<Long>> values) {
        String[] gateComponents = gateDef.split(" ");
        String operand1 = gateComponents[0];
        String operand2 = gateComponents[2];
        String op = gateComponents[1];
        return switch (op) {
            case "AND" -> () -> values.get(operand1).get() & values.get(operand2).get();
            case "OR" -> () -> values.get(operand1).get() | values.get(operand2).get();
            case "XOR" -> () -> values.get(operand1).get() ^ values.get(operand2).get();
            default -> throw new IllegalArgumentException("Unknown operation: " + op);
        };
    }

    private static String testInput1() {
        return "x00: 1\n" +
                "x01: 1\n" +
                "x02: 1\n" +
                "y00: 0\n" +
                "y01: 1\n" +
                "y02: 0\n" +
                "\n" +
                "x00 AND y00 -> z00\n" +
                "x01 XOR y01 -> z01\n" +
                "x02 OR y02 -> z02";
    }

    private static String testInput1_1() {
        return "x00: 1\n" +
                "x01: 0\n" +
                "x02: 1\n" +
                "x03: 1\n" +
                "x04: 0\n" +
                "y00: 1\n" +
                "y01: 1\n" +
                "y02: 1\n" +
                "y03: 1\n" +
                "y04: 1\n" +
                "\n" +
                "ntg XOR fgs -> mjb\n" +
                "y02 OR x01 -> tnw\n" +
                "kwq OR kpj -> z05\n" +
                "x00 OR x03 -> fst\n" +
                "tgd XOR rvg -> z01\n" +
                "vdt OR tnw -> bfw\n" +
                "bfw AND frj -> z10\n" +
                "ffh OR nrd -> bqk\n" +
                "y00 AND y03 -> djm\n" +
                "y03 OR y00 -> psh\n" +
                "bqk OR frj -> z08\n" +
                "tnw OR fst -> frj\n" +
                "gnj AND tgd -> z11\n" +
                "bfw XOR mjb -> z00\n" +
                "x03 OR x00 -> vdt\n" +
                "gnj AND wpb -> z02\n" +
                "x04 AND y00 -> kjc\n" +
                "djm OR pbm -> qhw\n" +
                "nrd AND vdt -> hwm\n" +
                "kjc AND fst -> rvg\n" +
                "y04 OR y02 -> fgs\n" +
                "y01 AND x02 -> pbm\n" +
                "ntg OR kjc -> kwq\n" +
                "psh XOR fgs -> tgd\n" +
                "qhw XOR tgd -> z09\n" +
                "pbm OR djm -> kpj\n" +
                "x03 XOR y03 -> ffh\n" +
                "x00 XOR y04 -> ntg\n" +
                "bfw OR bqk -> z06\n" +
                "nrd XOR fgs -> wpb\n" +
                "frj XOR qhw -> z04\n" +
                "bqk OR frj -> z07\n" +
                "y03 OR x01 -> nrd\n" +
                "hwm AND bqk -> z03\n" +
                "tgd XOR rvg -> z12\n" +
                "tnw OR pbm -> gnj";
    }

    private static String testInput2() {
        return testInput1();
    }
}
