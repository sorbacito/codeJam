package com.sorbac.adventOfCode.common;

import java.util.HashSet;
import java.util.Set;

public record Loc(long x, long y) {
    public static Loc of(int row, int col) {
        return new Loc(col, row);
    }

    public static Loc of(long row, long col) {
        return new Loc(col, row);
    }

    public static Loc parse(String location) {
        return parse(location, ",");
    }

    public static Loc parse(String location, String separator) {
        String[] split = location.split(separator);
        return new Loc(Long.parseLong(split[0]), Long.parseLong(split[1]));
    }

    public long row() {
        return y;
    }

    public long col() {
        return x;
    }

    public Loc move(Direction direction, int steps) {
        return switch (direction) {
            case UP -> up(steps);
            case DOWN -> down(steps);
            case LEFT -> left(steps);
            case RIGHT -> right(steps);
        };

    }

    public Loc moveTimes(Loc direction, int times) {
        Loc newDir = new Loc(this.x, this.y);
        for (int i = 0; i < times; i++) {
            newDir = newDir.add(direction);
        }
        return newDir;
    }

    public Loc move(Direction direction) {
        return switch (direction) {
            case UP -> up();
            case DOWN -> down();
            case LEFT -> left();
            case RIGHT -> right();
        };
    }

    public Loc right() {
        return right(1);
    }

    public Loc right(int steps) {
        return new Loc(x + steps, y);
    }

    public Loc left() {
        return left(1);
    }

    public Loc left(int steps) {
        return new Loc(x - steps, y);
    }

    public Loc down() {
        return down(1);
    }

    public Loc down(int steps) {
        return new Loc(x, y + steps);
    }

    public Loc up() {
        return up(1);
    }

    public Loc up(int steps) {
        return new Loc(x, y - steps);
    }

    public Loc add(Loc other) {
        return new Loc(x + other.x, y + other.y);
    }

    public Loc subtract(Loc other) {
        return new Loc(x - other.x, y - other.y);
    }

    public int manhattanDistance(Loc other) {
        return (int) (Math.abs(x - other.x) + Math.abs(y - other.y));
    }

    public Set<Loc> getLocsWithinManhattanDistance(int distance) {
        Set<Loc> result = new HashSet<>();
        for (int row = (int) this.row() - distance; row <= this.row() + distance; row++) {
            for (int col = (int) this.col() - distance; col <= this.col() + distance; col++) {
                Loc newLoc = Loc.of(row, col);
                if (this.manhattanDistance(newLoc) <= distance) {
                    result.add(newLoc);
                }
            }
        }
        return result;
    }
}
