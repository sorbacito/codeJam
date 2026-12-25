package com.sorbac.adventOfCode.year2024.day;

import com.sorbac.adventOfCode.common.Pair;
import com.sorbac.adventOfCode.common.Tuple;
import com.sorbac.adventOfCode.year2024.Day2024;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

public class Day17 extends Day2024 {
    private static final int DAY = Integer.parseInt(Day17.class.getSimpleName().replaceFirst("Day", ""));

    protected Day17() {
        super(DAY);
    }

    protected Day17(String input) {
        super(DAY, input);
    }

    public static void main(String[] args) {
        new Day17().printParts("2,3,4,7,5,7,3,0,7", 190384609508367L);
        new Day17(createInput("0", "0", "9", "2,6")).printPart1("");
        new Day17(createInput("10", "0", "0", "5,0,5,1,5,4")).printPart1("0,1,2");
        new Day17(createInput("2024", "0", "0", "0,1,5,4,3,0")).printPart1("4,2,5,6,7,7,7,7,3,1,0");
        new Day17(createInput("0", "29", "0", "1,7")).printPart1("");
        new Day17(createInput("0", "2024", "43690", "4,0")).printPart1("");
        new Day17(testInput1()).printPart1("4,6,3,5,6,3,5,2,1,0");
        new Day17(testInput2()).printPart2(117440L);
    }

    @Override
    protected Object part1() {
        List<String> dayLines = dayStreamLines().toList();
        long regA = Long.parseLong(dayLines.get(0).split(" ")[2]);
        long regB = Long.parseLong(dayLines.get(1).split(" ")[2]);
        long regC = Long.parseLong(dayLines.get(2).split(" ")[2]);
        List<Long> program = Arrays.stream(dayLines.get(4).split(" ")[1].split(",")).mapToLong(Long::parseLong).boxed().toList();
        Pair<Tuple<Long, Long, Long>, List<Long>> programFinished = runProgram(regA, regB, regC, program);
        String regs = programFinished.left().asList().stream().map(Object::toString).collect(Collectors.joining(","));
        String counts = programFinished.right().stream().map(String::valueOf).collect(Collectors.joining(","));
        return counts;
    }

    @Override
    protected Object part2() {
        List<String> dayLines = dayStreamLines().toList();
        long regA = Long.parseLong(dayLines.get(0).split(" ")[2]);
        long regB = Long.parseLong(dayLines.get(1).split(" ")[2]);
        long regC = Long.parseLong(dayLines.get(2).split(" ")[2]);
        List<Long> program = Arrays.stream(dayLines.get(4).split(" ")[1].split(",")).mapToLong(Long::parseLong).boxed().toList();
        return calculateProgram2(regB, regC, program);
    }

    private long calculateProgram2(long regB, long regC, List<Long> program) {
        long base = (long) Math.pow(8, program.size() - 1);
        Deque<Pair<Integer, Long>> results = new LinkedList<>();
        results.add(new Pair<>(program.size() - 1, base));
        while(!results.isEmpty()) {
            Pair<Integer, Long> current = results.pollFirst();
            int numPosition = current.left();
            long curResult = current.right();
            if (numPosition == -1) {
                Pair<Tuple<Long, Long, Long>, List<Long>> check = runProgram(curResult, regB, regC, program);
                if (!check.right().equals(program)) {
                    throw new IllegalStateException("Program not found");
                }
                return curResult;
            }
            long add = (long) Math.pow(8, numPosition);
            for (int j = 7; j >= 0; j--) {
                long myRegA = curResult + (add * j);
                Pair<Tuple<Long, Long, Long>, List<Long>> output = runProgram(myRegA, regB, regC, program);
                Long outputVal = output.right().get(numPosition);
                Long programVal = program.get(numPosition);
                if(Objects.equals(programVal, outputVal)) {
                    results.addFirst(new Pair<>(numPosition - 1, myRegA));
                }
            }
        }
        return -1;
    }

    private long runProgram2(long regA, long regB, long regC, List<Long> program) {
        long nums = 5;
        long smallestRegA = 0; //(nums == 1) ? 0L : 1L << (nums - 1)*3;
        while (smallestRegA < 1L << nums*3) {
            long myRegA = smallestRegA;
            long myRegB = regB;
            long myRegC = regC;
            int idx = 0;
            List<Long> output = new ArrayList<>();
            while (idx >= 0 && idx < program.size() - 1) {
                long op = program.get(idx);
                long literal = program.get(idx + 1);
                Optional<Long> combo = getCombo(literal, myRegA, myRegB, myRegC);
                switch ((int) op) {
                    case 0:
                        myRegA = myRegA >> combo.orElseThrow();
                        break;
                    case 1:
                        myRegB = myRegB ^ literal;
                        break;
                    case 2:
                        // I want to gent the last 3 bits of combo
                        myRegB = combo.orElseThrow() & 7;
                        break;
                    case 3:
                        if(myRegA != 0) {
                            idx = (int) (literal - 2);
                        }
                        break;
                    case 4:
                        myRegB = myRegB ^ myRegC;
                        break;
                    case 5:
                        output.add(combo.orElseThrow() & 7);
                        if (oneIsPrefixOfAnother(program, output) && output.size() == program.size()) {
                            return smallestRegA;
                        }
//                        if (!oneIsPrefixOfAnother(program, output)) {
//                            idx = -10; // breaks the while loop
//                        } else {
//                            if (output.size() == program.size()) {
//                                return smallestRegA;
//                            }
//                        }
                        break;
                    case 6:
                        myRegB = myRegA >> combo.orElseThrow();
                        break;
                    case 7:
                        myRegC = myRegA >> combo.orElseThrow();
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown operation: " + op);
                }
                idx += 2;
            }
            System.out.println(smallestRegA + "\t\t" + output.stream().map(String::valueOf).collect(Collectors.joining(",")));
            smallestRegA++;
//            if (smallestRegA % 1000_000_000 == 0) {
//                System.out.println(smallestRegA);
//            }
        }
        return -1;
    }

    private boolean oneIsPrefixOfAnother(List<Long> list1, List<Long> list2) {
        for (int i = 0; i < Math.min(list1.size(), list2.size()); i++) {
            if (!Objects.equals(list1.get(i), list2.get(i))) {
                return false;
            }
        }
        return true;
    }

    private Pair<Tuple<Long, Long, Long>,List<Long>> runProgram(long regA, long regB, long regC, List<Long> program) {
        int idx = 0;
        List<Long> output = new ArrayList<>();
        while (idx >= 0 && idx < program.size() - 1) {
            long op = program.get(idx);
            long literal = program.get(idx + 1);
            Optional<Long> combo = getCombo(literal, regA, regB, regC);
            switch ((int) op) {
                case 0:
                    regA = regA / (long) Math.pow(2, combo.orElseThrow());
                    break;
                case 1:
                    regB = regB ^ literal;
                    break;
                case 2:
                    regB = combo.orElseThrow() & 7;
                    break;
                case 3:
                    if(regA != 0) {
                        idx = (int) (literal - 2);
                    }
                    break;
                case 4:
                    regB = regB ^ regC;
                    break;
                case 5:
                    output.add(combo.orElseThrow() & 7);
                    break;
                case 6:
                    regB = (long) (regA / Math.pow(2, combo.orElseThrow()));
                    break;
                case 7:
                    regC = (long) (regA / Math.pow(2, combo.orElseThrow()));
                    break;
                default:
                    throw new IllegalArgumentException("Unknown operation: " + op);
            }
            idx += 2;
        }
        return new Pair<>(new Tuple<>(regA, regB, regC), output);
    }

    private Optional<Long> getCombo(long value, long regA, long regB, long regC) {
        return switch ((int) value) {
            case 0 -> Optional.of(0L);
            case 1 -> Optional.of(1L);
            case 2 -> Optional.of(2L);
            case 3 -> Optional.of(3L);
            case 4 -> Optional.of(regA);
            case 5 -> Optional.of(regB);
            case 6 -> Optional.of(regC);
            case 7 -> Optional.empty();
            default -> throw new IllegalArgumentException("Unknown value: " + value);
        };
    }

    private static String testInput1() {
        return createInput("729", "0", "0", "0,1,5,4,3,0");
    }

    private static String createInput(String regA, String regB, String regC, String ops) {
        return "Register A: " + regA + "\n" +
                "Register B: " + regB + "\n" +
                "Register C: " + regC + "\n" +
                "\n" +
                "Program: " + ops;
    }


    private static String testInput2() {
        return "Register A: 2024\n" +
                "Register B: 0\n" +
                "Register C: 0\n" +
                "\n" +
                "Program: 0,3,5,4,3,0";
    }
}
