package com.sorbac.adventOfCode.year2024.day;

import com.sorbac.adventOfCode.common.Pair;
import com.sorbac.adventOfCode.year2024.Day2024;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Queue;
import java.util.Set;
import java.util.Stack;
import java.util.stream.Stream;

public class Day5 extends Day2024 {
    private static final int DAY = Integer.parseInt(Day5.class.getSimpleName().replaceFirst("Day", ""));

    protected Day5() {
        super(DAY);
    }

    protected Day5(String input) {
        super(DAY, input);
    }

    public static void main(String[] args) {
        new Day5().printParts(6951, 4121);
        new Day5(testInput()).printPart1(143);
        new Day5(testInput()).printPart2(123);
    }

    private static String testInput() {
        return "47|53\n" +
                "97|13\n" +
                "97|61\n" +
                "97|47\n" +
                "75|29\n" +
                "61|13\n" +
                "75|53\n" +
                "29|13\n" +
                "97|29\n" +
                "53|29\n" +
                "61|53\n" +
                "97|53\n" +
                "61|29\n" +
                "47|13\n" +
                "75|47\n" +
                "97|75\n" +
                "47|61\n" +
                "75|61\n" +
                "47|29\n" +
                "75|13\n" +
                "53|13\n" +
                "\n" +
                "75,47,61,53,29\n" +
                "97,61,53,29,13\n" +
                "75,29,13\n" +
                "75,97,47,61,53\n" +
                "61,13,29\n" +
                "97,13,75,29,47";
    }

    @Override
    protected Object part1() {
        String input = day();
        String[] parts = input.split("\n\n");
        List<Pair<Integer, Integer>> rules = List.of(parts[0].split("\n")).stream().map(rule -> {
            String[] ruleParts = rule.split("\\|");
            return new Pair<>(Integer.parseInt(ruleParts[0]), Integer.parseInt(ruleParts[1]));
        }).toList();
        return Stream.of(parts[1].split("\n")).map(line -> Arrays.asList(line.split(",")))
                .map(l -> l.stream().map(Integer::parseInt).toList())
                .mapToInt(l -> process(rules, l)).sum();
    }

    private int process(List<Pair<Integer, Integer>> rules, List<Integer> list) {
        for (Pair<Integer, Integer> rule : rules) {
            int indexFirst = indexOf(list, rule.getFirst());
            int indexSecond = indexOf(list, rule.getSecond());
            if(indexFirst != -1 && indexSecond != -1 &&
                    indexFirst > indexSecond) {
                return 0;
            }
        }
        return list.get(list.size()/2);
    }

    private int indexOf(List<Integer> list, Integer value) {
        for (int i = 0; i < list.size(); i++) {
            if(list.get(i).equals(value)) {
                return i;
            }
        }
        return -1;
    }

    @Override
    protected Object part2() {
        String input = day();
        String[] parts = input.split("\n\n");
        List<Pair<Integer, Integer>> rules = List.of(parts[0].split("\n")).stream().map(rule -> {
            String[] ruleParts = rule.split("\\|");
            return new Pair<>(Integer.parseInt(ruleParts[0]), Integer.parseInt(ruleParts[1]));
        }).toList();
        return Stream.of(parts[1].split("\n")).map(line -> Arrays.asList(line.split(",")))
                .map(l -> l.stream().map(Integer::parseInt).toList())
                .mapToInt(l -> process2(rules, l)).sum();
    }

    private int process2(List<Pair<Integer, Integer>> rules, List<Integer> list) {
        for (Pair<Integer, Integer> rule : rules) {
            int indexFirst = indexOf(list, rule.getFirst());
            int indexSecond = indexOf(list, rule.getSecond());
            if(indexFirst != -1 && indexSecond != -1 &&
                    indexFirst > indexSecond) {
                return orderComparator(rules, list);
            }
        }
        return 0;
    }

    private int orderComparator(List<Pair<Integer, Integer>> rules, List<Integer> list) {
        List<Integer> sortedList = new ArrayList<>(list);
        Comparator<Integer> comparator = createComparator(rules);
        sortedList.sort(comparator);
        return sortedList.get(sortedList.size()/2);
    }

    private Comparator<Integer> createComparator(List<Pair<Integer, Integer>> rules) {
        return (o1, o2) -> {
            Optional<Pair<Integer, Integer>> isSmaller = rules.stream()
                    .filter(rule -> rule.getFirst().equals(o1) && rule.getSecond().equals(o2)).findFirst();
            if (isSmaller.isPresent()) {
                return -1;
            }
            Optional<Pair<Integer, Integer>> isBigger = rules.stream()
                    .filter(rule -> rule.getFirst().equals(o2) && rule.getSecond().equals(o1)).findFirst();
            if (isBigger.isPresent()) {
                return 1;
            }
            return 0;
        };
    }

    private int order(List<Pair<Integer, Integer>> rules, List<Integer> numbers) {
        // Create a graph representation
        Map<Integer, List<Integer>> graph = new HashMap<>();
        Set<Integer> nodes = new HashSet<>(numbers);

        for (Pair<Integer, Integer> rule : rules) {
            int x = rule.getFirst();
            int y = rule.getSecond();
            if(numbers.contains(x) && numbers.contains(y)) {
                graph.putIfAbsent(x, new ArrayList<>());
                graph.putIfAbsent(y, new ArrayList<>());
                graph.get(x).add(y);
                nodes.add(x);
                nodes.add(y);
            }
        }

        // Perform topological sort
        List<Integer> result = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();
        Stack<Integer> stack = new Stack<>();

        for (int node : nodes) {
            if (!visited.contains(node)) {
                topologicalSort(node, graph, visited, stack);
            }
        }

        while (!stack.isEmpty()) {
            result.add(stack.pop());
        }

        // Filter the result to include only numbers from the original list
//        result.retainAll(numbers);
        return result.get(result.size() / 2);
    }

    private void topologicalSort(int node, Map<Integer, List<Integer>> graph,
                                 Set<Integer> visited, Stack<Integer> stack) {
        visited.add(node);
        List<Integer> neighbors = graph.getOrDefault(node, new ArrayList<>());
        for (int neighbor : neighbors) {
            if (!visited.contains(neighbor)) {
                topologicalSort(neighbor, graph, visited, stack);
            }
        }
        stack.push(node);
    }
    public int adjustOrder(List<Pair<Integer, Integer>> rules, List<Integer> numbers) {
        Map<Integer, Set<Integer>> graph = new HashMap<>();
        Set<Integer> allNumbers = new HashSet<>(numbers);

        // Build the graph
        for (Pair<Integer, Integer> rule : rules) {
            int x = rule.getFirst();
            int y = rule.getSecond();
            graph.putIfAbsent(x, new HashSet<>());
            graph.get(x).add(y);
            allNumbers.add(x);
            allNumbers.add(y);
        }

        // Perform topological sort
        List<Integer> sortedOrder = topologicalSort2(graph, allNumbers);

//        // If topological sort fails (cycle detected), return the original list
//        if (sortedOrder == null) {
//            return numbers;
//        }
//
//        // Create a map of number to its position in the sorted order
//        Map<Integer, Integer> positionMap = new HashMap<>();
//        for (int i = 0; i < sortedOrder.size(); i++) {
//            positionMap.put(sortedOrder.get(i), i);
//        }
//
//        // Sort the original list based on the positions in the sorted order
//        numbers.sort(Comparator.comparingInt(positionMap::getOrDefault));

        return sortedOrder.get(sortedOrder.size() / 2);
    }

    private List<Integer> topologicalSort2(Map<Integer, Set<Integer>> graph, Set<Integer> allNumbers) {
        Map<Integer, Integer> inDegree = new HashMap<>();
        for (int num : allNumbers) {
            inDegree.put(num, 0);
        }
        for (Set<Integer> edges : graph.values()) {
            for (int num : edges) {
                inDegree.put(num, inDegree.get(num) + 1);
            }
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int num : allNumbers) {
            if (inDegree.get(num) == 0) {
                queue.offer(num);
            }
        }

        List<Integer> result = new ArrayList<>();
        while (!queue.isEmpty()) {
            int num = queue.poll();
            result.add(num);
            if (graph.containsKey(num)) {
                for (int neighbor : graph.get(num)) {
                    inDegree.put(neighbor, inDegree.get(neighbor) - 1);
                    if (inDegree.get(neighbor) == 0) {
                        queue.offer(neighbor);
                    }
                }
            }
        }

        // Check if all nodes were visited (no cycle)
        return result.size() == allNumbers.size() ? result : null;
    }
}
