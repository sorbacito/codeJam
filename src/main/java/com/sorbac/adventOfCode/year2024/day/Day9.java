package com.sorbac.adventOfCode.year2024.day;

import com.sorbac.adventOfCode.common.Pair;
import com.sorbac.adventOfCode.year2024.Day2024;

import java.util.ArrayList;
import java.util.List;

public class Day9 extends Day2024 {
    private static final int DAY = Integer.parseInt(Day9.class.getSimpleName().replaceFirst("Day", ""));

    protected Day9() {
        super(DAY);
    }

    protected Day9(String input) {
        super(DAY, input);
    }

    public static void main(String[] args) {
        new Day9().printParts();
//        new Day9(testInput1()).printPart1(1928L);
        new Day9(testInput2()).printPart2(2858L);
    }

    private static int checkSum(String s) {
        return 0;
    }

    private static String testInput1() {
        return "2333133121414131402";
    }

    private static String testInput2() {
        return testInput1();
    }

    @Override
    protected Object part2() {
        List<Integer> indices = new ArrayList<>(day().chars().map(c -> c - '0').boxed().toList());
        List<Pair<Boolean, Integer>> blocks = new ArrayList<>();

        for(int i = 0; i < indices.size(); i++) {
            int blockNumber = i / 2;
            for (int j = 0; j < indices.get(i); j++) {
                boolean isBlock = i % 2 == 0;
                blocks.add(Pair.of(isBlock, isBlock ? blockNumber : -1));
            }
        }


        int indexToMove = blocks.size() - 1;
        while (indexToMove > 0) {
            indexToMove = nextToMoveBlock(indexToMove, blocks);
            if (indexToMove == -1) {
                break;
            }
            int blockSize = calculateBlockSize(indexToMove, blocks);
            int indexFree = nextFreeSpace(blocks, blockSize);
            if (indexFree == -1 || indexFree >= indexToMove) {
                indexToMove--;
                continue;
            }
            for(int i = 0; i < blockSize; i++) {
                Pair<Boolean, Integer> freeItem = blocks.get(indexFree + i);
                Pair<Boolean, Integer> toMove = blocks.get(indexToMove + i);
                blocks.set(indexFree + i, toMove);
                blocks.set(indexToMove + i, freeItem);
            }
        }

        return checkSum(blocks);
    }

    private int nextFreeSpace(List<Pair<Boolean, Integer>> blocks, int blockSize) {
        for (int i = 0; i < blocks.size(); i++) {
            if (!blocks.get(i).getFirst()) {
                int blockSizeFree = calculateBlockSize(i, blocks);
                if (blockSizeFree >= blockSize) {
                    return i;
                }
            }
        }
        return -1;
    }

    private int calculateBlockSize(int idx, List<Pair<Boolean, Integer>> blocks) {
        int blockSize = 0;
        boolean firstB = blocks.get(idx).getFirst();
        int value = blocks.get(idx).getSecond();
        while(idx < blocks.size()
                && blocks.get(idx).getFirst() == firstB
                && blocks.get(idx).getSecond() == value) {
            blockSize ++;
            idx++;
        }
        return blockSize;
    }

    private int nextToMoveBlock(int i, List<Pair<Boolean, Integer>> blocks) {
        i = nextToMove(i, blocks);
        int value = blocks.get(i).getSecond();
        while(i >= 0 && blocks.get(i).getSecond() == value) {
            i--;
        }
        return i >= 0 ? i + 1 : -1;
    }

    @Override
    protected Object part1() {
        List<Integer> indices = new ArrayList<>(day().chars().map(c -> c - '0').boxed().toList());
        List<Pair<Boolean, Integer>> blocks = new ArrayList<>();

        for(int i = 0; i < indices.size(); i++) {
            int blockNumber = i / 2;
            for (int j = 0; j < indices.get(i); j++) {
                boolean isBlock = i % 2 == 0;
                blocks.add(Pair.of(isBlock, isBlock ? blockNumber : -1));
            }
        }

        int indexFree = nextFree(0, blocks);
        int indexToMove = blocks.size() - 1;
//        int blocksMoved = 0;
        while (true) {
            Pair<Boolean, Integer> toMove = blocks.get(indexFree);
            blocks.set(indexFree, blocks.get(indexToMove));
            blocks.set(indexToMove, toMove);
            indexFree = nextFree(indexFree + 1, blocks);
//            if (!blocks.get(indexToMove - 1).getFirst()) {
//                blocksMoved++;
//            }
            indexToMove = nextToMove(indexToMove - 1, blocks);
            if (indexFree == -1 || indexToMove == -1 || indexToMove < indexFree) {
                break;
            }
        }

        return checkSum(blocks);
    }

    private long checkSum(List<Pair<Boolean, Integer>> blocks) {
        long result = 0;
        for (int i = 0; i < blocks.size(); i++) {
            if (blocks.get(i).getFirst()) {
                result += (long) i * blocks.get(i).getSecond();
            }
        }
        return result;
    }

    private int nextToMove(int idx, List<Pair<Boolean, Integer>> blocks) {
        while (idx >= 0 && !blocks.get(idx).getFirst()) {
            idx--;
        }
        return idx >= 0 ? idx : -1;
    }

    private int beforeFirstFree(int idx, List<Pair<Boolean, Integer>> blocks) {
        while (idx >= 0 && blocks.get(idx).getFirst()) {
            idx--;
        }
        return idx >= 0 ? idx : -1;
    }

    private int nextFree(int idx, List<Pair<Boolean, Integer>> blocks) {
        while (idx < blocks.size() && blocks.get(idx).getFirst()) {
            idx++;
        }
        return idx >= blocks.size() ? -1 : idx;
    }
}
