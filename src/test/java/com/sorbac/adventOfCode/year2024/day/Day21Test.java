package com.sorbac.adventOfCode.year2024.day;

import com.sorbac.adventOfCode.common.Tuple;
import org.hamcrest.core.Is;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.HashMap;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.core.Is.is;

public class Day21Test {

    private Day21 day21;
    private HashMap<Tuple<Character, Character, Integer>, Long> cache;

    @BeforeMethod
    public void setUp() {
        day21 = new Day21();
        cache = new HashMap<>();
    }

    @Test
    public void testX() {
        // < -> v<<A
        assertThat(day21.calculateMinDirPushes("<", 1, cache), is(4L));
        // < -> v<<A -> v<A<AA>>^A
        assertThat(day21.calculateMinDirPushes("<", 2, cache), is(10L));
    }
}
