package com.sorbac.adventOfCode.year2016.day;


import com.sorbac.adventOfCode.year2016.Day2016;

import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day9 extends Day2016 {
    private static final int DAY = Integer.parseInt(Day9.class.getSimpleName().replaceFirst("Day", ""));

    protected Day9() {
        super(DAY);
    }

    protected Day9(String input) {
        super(DAY, input);
    }

    public static void main(String[] args) {
        new Day9().printParts(107035);
//        new Day9("ADVENT").printPart1(6);
//        new Day9("A(1x5)BC").printPart1(7);
//        new Day9("(3x3)XYZ").printPart1(9);
//        new Day9("(6x1)(1x3)A").printPart1(6);
//        new Day9("X(8x2)(3x3)ABCY").printPart1(18);
        new Day9("(3x3)XYZ").printPart2("XYZXYZXYZ".length());
        new Day9("X(8x2)(3x3)ABCY").printPart2("XABCABCABCABCABCABCY".length());
        new Day9("(27x12)(20x12)(13x14)(7x10)(1x12)A").printPart2(241920);
        new Day9("(25x3)(3x3)ABC(2x3)XY(5x2)PQRSTX(18x9)(3x2)TWO(5x7)SEVEN").printPart2(445);
    }

    private static String testInput1() {
        return null;
    }

    private static String testInput2() {
        return testInput1();
    }
    @Override
    protected Object part1() {
        String input = day().replaceAll("\\s", "");
        String result = decompress(input);
        return result.length();
    }

    private static String decompress(String input) {
        String result = "";
        int index = 0;
        while(index < input.length()) {
            Pattern pattern = Pattern.compile("\\((\\d+)x(\\d+)\\)");
            Matcher matcher = pattern.matcher(input).region(index, input.length());
            if (matcher.find()) {
                int length = Integer.parseInt(matcher.group(1));
                int times = Integer.parseInt(matcher.group(2));
                String toRepeat = input.substring(matcher.end(), matcher.end() + length);
                String repeated = toRepeat.repeat(times);
                result += input.substring(index, matcher.start()) + repeated;
                index = matcher.end() + length;
            } else {
                break;
            }
        }
        result += input.substring(index);
        return result;
    }

    private static long decompress2(String input) {
        long result = 0;
        int index = 0;
        while(index < input.length()) {
            Pattern pattern = Pattern.compile("\\((\\d+)x(\\d+)\\)");
            Matcher matcher = pattern.matcher(input).region(index, input.length());
            if (matcher.find()) {
                int length = Integer.parseInt(matcher.group(1));
                int times = Integer.parseInt(matcher.group(2));
                long toRepeat = decompress2(input.substring(matcher.end(), matcher.end() + length));
                long repeated = toRepeat * times;
                result += matcher.start() - index + repeated;
                index = matcher.end() + length;
            } else {
                break;
            }
        }
        result += input.substring(index).length();
        return result;
    }

    @Override
    protected Object part2() {
        String input = day().replaceAll("\\s", "");
//        String result = ;
        return decompress2(input);
    }
}
