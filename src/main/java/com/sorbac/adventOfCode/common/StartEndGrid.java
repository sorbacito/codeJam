package com.sorbac.adventOfCode.common;

import lombok.EqualsAndHashCode;
import lombok.Value;

@EqualsAndHashCode(callSuper = true)
@Value
public class StartEndGrid extends Grid {
    char start;
    char end;

    public StartEndGrid(char[][] grid, char start, char end) {
        super(grid);
        this.start = start;
        this.end = end;
    }

    public StartEndGrid(int width, int height, char c, char start, char end) {
        super(width, height, c);
        this.start = start;
        this.end = end;
    }

    public StartEndGrid(String grid, char start, char end) {
        super(grid);
        this.start = start;
        this.end = end;
    }

    public Loc getStartLoc() {
        return getLocOf(start);
    }

    public Loc getEndLoc() {
        return getLocOf(end);
    }
}
