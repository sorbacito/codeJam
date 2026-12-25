package com.sorbac.adventOfCode.year2025.day;

import com.sorbac.adventOfCode.year2025.Day2025;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Day6 extends Day2025 {
    private static final int DAY = Integer.parseInt(Day6.class.getSimpleName().replaceFirst("Day", ""));

    protected Day6() {
        super(DAY);
    }

    protected Day6(String input) {
        super(DAY, input);
    }

    public static void main(String[] args) {
        new Day6().printParts();
        // 7858808475933 too low
        new Day6(testInput1()).printPart1(4277556L);
        new Day6(testInput2()).printPart2(BigInteger.valueOf(3263827));
    }

    @Override
    protected Object part1() {
        long result = 0;
        List<String> rows = Arrays.asList(day().split("\n"));
        List<String> numbers = rows.subList(0, rows.size() - 1);
        List<List<Long>> nums = numbers.stream().map(row -> readRow(row)).collect(Collectors.toList());
        List<String> operands = Arrays.stream(rows.getLast().split(" ")).filter(s -> !s.isEmpty()).toList();
        for (int i = 0; i < operands.size(); i++) {
            int idx = i;
            if (operands.get(i).equals("*")) {
                result += nums.stream().mapToLong(row -> row.get(idx)).reduce(1L, (a, b) -> a * b);
            } else {
                result += nums.stream().mapToLong(row -> row.get(idx)).sum();
            }
        }
        return result;
    }

    private List<Long> readRow(String row) {
        return Arrays.stream(row.split(" ")).filter(s -> !s.isEmpty()).map(Long::parseLong).toList();
    }

    @Override
    protected Object part2() {
        List<String> rows = Arrays.asList(day().split("\n"));
        List<String> numbers = rows.subList(0, rows.size() - 1);
        List<Integer> separators = IntStream.range(0, rows.getFirst().length() - 1).boxed().collect(Collectors.toList());
        for (int i = 0; i < numbers.size(); i++) {
            List<Integer> toRemove = new ArrayList<>();
            for (int j = 0; j < separators.size(); j++) {
                if (numbers.get(i).charAt(separators.get(j)) != ' ') {
                    toRemove.add(separators.get(j));
                }
            }
            separators.removeAll(toRemove);
        }
        separators.addFirst(-1);
        separators.add(rows.getFirst().length());
        BigInteger result = BigInteger.ZERO;
        List<String> operands = Arrays.stream(rows.getLast().split(" ")).filter(s -> !s.isEmpty()).toList();
        for (int i = 0; i < operands.size(); i++) {
            int idx = i;
            BigInteger operandResult = BigInteger.ZERO;
            if (operands.get(i).equals("*")) {
                operandResult = BigInteger.ONE;
                for (int j = separators.get(idx + 1) - 1; j > separators.get(idx); j--) {
                    BigInteger number = BigInteger.ZERO;
                    for (int k = 0; k < numbers.size(); k++) {
                        char c = numbers.get(k).charAt(j);
                        if (c == ' ') {
                            continue;
                        }
                        number = number.multiply(BigInteger.TEN).add(BigInteger.valueOf(c - '0'));
                    }
                    operandResult = operandResult.multiply(number);
                }
            } else {
                operandResult = BigInteger.ZERO;
                for (int j = separators.get(idx + 1) - 1; j > separators.get(idx); j--) {
                    BigInteger number = BigInteger.ZERO;
                    for (int k = 0; k < numbers.size(); k++) {
                        char c = numbers.get(k).charAt(j);
                        if (c == ' ') {
                            continue;
                        }
                        number = number.multiply(BigInteger.TEN).add(BigInteger.valueOf(c - '0'));
                    }
                    operandResult = operandResult.add(number);
                }
            }
            result = result.add(operandResult);
        }
        return result;
    }

    private static String testInput1() {
        return "123 328  51 64 \n" +
                " 45 64  387 23 \n" +
                "  6 98  215 314\n" +
                "*   +   *   +  ";
    }

    private static String testInput2() {
        return "123 328  51 64 \n" +
                " 45 64  387 23 \n" +
                "  6 98  215 314\n" +
                "*   +   *   +  ";
    }
}
