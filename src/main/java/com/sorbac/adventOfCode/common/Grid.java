package com.sorbac.adventOfCode.common;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Grid {
    private final char[][] grid;

    public Grid(char[][] grid) {
        this.grid = grid;
    }

    public Grid(int width, int height, char c) {
        this.grid = new char[height][width];
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                grid[i][j] = c;
            }
        }
    }

    public Grid(String grid) {
        this.grid = Arrays.stream(grid.split("\n")).map(String::toCharArray).toArray(char[][]::new);
    }

    public Grid copy() {
        char[][] result = new char[grid.length][];
        for (int i = 0; i < grid.length; i++) {
            result[i] = grid[i].clone(); // Cloning each inner array
        }

        return new Grid(result);
    }

    public int cols() {
        return width();
    }

    public int rows() {
        return height();
    }

    public int width() {
        return grid[0].length;
    }

    public int height() {
        return grid.length;
    }

    public void apply(Function<Loc, Character> mapping) {
        apply(new Loc(0, 0), new Loc(grid[0].length - 1, grid.length - 1), mapping);
    }

    public void apply(Loc start, Loc end, Function<Loc, Character> mapping) {
        for (int row = (int) start.row(); row <= end.row(); row++) {
            for (int col = (int) start.col(); col <= end.col(); col++) {
                grid[row][col] = mapping.apply(Loc.of(row, col));
            }
        }
    }

    public char get(Loc loc) {
        return grid[(int) loc.row()][(int) loc.col()];
    }

    public void set(Loc loc, char value) {
        grid[(int) loc.row()][(int) loc.col()] = value;
    }

    public boolean isOnEdge(Loc loc) {
        return loc.row() == 0 || loc.row() == grid.length - 1 || loc.col() == 0 || loc.col() == grid[0].length - 1;
    }

    public boolean isInGrid(Loc loc) {
        return loc.row() >= 0 && loc.row() < grid.length && loc.col() >= 0 && loc.col() < grid[0].length;
    }

    public boolean isOutOfBounds(Loc loc) {
        return !isInGrid(loc);
    }

    public boolean contains(Loc loc) {
        return loc.row() >= 0 && loc.row() < grid.length && loc.col() >= 0 && loc.col() < grid[0].length;
    }

    public long count(char... chars) {
        String stringOfChars = new String(chars);
        return getCharStream()
                .filter(c -> stringOfChars.chars().anyMatch(i -> i == c)).count();
    }

    public List<Pair<Loc, Character>> getLocAndValues() {
        List<Pair<Loc, Character>> result = new ArrayList<>();
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                result.add(new Pair<>(Loc.of(row, col), grid[row][col]));
            }
        }
        return result;
    }

    public IntStream getCharStream() {
        return Arrays.stream(grid).flatMapToInt(row -> new String(row).chars());
    }

    public void print() {
        print(Function.identity());
    }

    public void print(Function<Character, Character> mapping) {
        System.out.println(toString(mapping));
    }

    @Override
    public String toString() {
        return toString(Function.identity());
    }

    public String toString(Function<Character, Character> mapping) {
        StringBuilder result = new StringBuilder();
        Arrays.stream(grid).forEach(row -> {
            for (Character c : row) {
                result.append(mapping.apply(c));
            }
            result.append("\n");
        });
        return result.toString();
    }

    public Loc getLocOf(char c) {
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                if (grid[row][col] == c) {
                    return Loc.of(row, col);
                }
            }
        }
        return null;
    }

    public Set<Loc> getAdjacentLocs(Loc loc) {
        return getAdjacentLocsStream(loc).collect(Collectors.toSet());
    }

    public Stream<Loc> getAdjacentLocsStream(Loc loc) {
        return Stream.of(loc.up(), loc, loc.down()).flatMap(l -> Stream.of(l.left(), l, l.right()))
                .filter(this::isInGrid)
                .filter(l -> !l.equals(loc));
    }

    public Set<Loc> getGraphVertices(Set<Character> verticesValues) {
        return getLocAndValues().stream()
                .filter(pair -> verticesValues.contains(pair.getSecond())).map(Pair::getFirst)
                .collect(Collectors.toSet());
    }

    public Set<Tuple<Loc, Loc, Direction>> getGraphEdges(Set<Character> verticesValues, Set<Direction> possibleDirections) {
        Set<Loc> vertices = getGraphVertices(verticesValues);
        return vertices.stream().flatMap(v -> possibleDirections.stream().map(d -> new Tuple<>(v, v.move(d), d)))
                .filter(tuple -> vertices.contains(tuple.b())).collect(Collectors.toSet());
    }
}
