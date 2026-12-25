package com.sorbac.adventOfCode.year2025.day;

import org.testng.annotations.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

public class Day2Test {

    @Test
    public void testFindAllInvalidIds2() {
        Object[] array = new Day2().findAllInvalidIds2(998, 1012).toArray();
        // hamcrest assert that array contains all values
        assertThat(array, is(new long[]{998, 1010}));
    }
}
